import java.util.concurrent.Semaphore;

// Enforces a max-devices policy for a TUF+ account
class TUFPlusAccount {

    // fixed number of login permits (tokens)
    private final Semaphore deviceSlots;

    // constructor sets permit count
    public TUFPlusAccount(int maxDevices) {
        this.deviceSlots = new Semaphore(maxDevices);
    }

    // user attempts to log in
    public boolean login(String user) throws InterruptedException {
        System.out.println(user + " trying to log in...");

        // try to grab a permit immediately (non-blocking)
        if (deviceSlots.tryAcquire()) {
            System.out.println(user + " successfully logged in.");
            return true;
        } else {
            System.out.println(user + " denied login - too many devices.");
            return false;
        }
    }

    // user logs out and returns the permit
    public void logout(String user) {
        System.out.println(user + " logging out.");
        deviceSlots.release();  // release permit for next device
    }
}

// Quick demo – 2 device limit
class SemaphoresDemo {
    public static void main(String[] args) throws InterruptedException {
        TUFPlusAccount account = new TUFPlusAccount(2);

        Thread u1 = new Thread(() -> {
            try {
                if (account.login("User-A")) {
                    Thread.sleep(500);  // simulate watching a video
                    account.logout("User-A");
                }
            } catch (InterruptedException ignored) {

            }
        });
        Thread u2 = new Thread(() -> {
            try {
                if (account.login("User-B")) {
                    Thread.sleep(500);  // simulate watching a video
                    account.logout("User-B");
                }
            } catch (InterruptedException ignored) {

            }
        });
        // should fail first
        Thread u3 = new Thread(() -> {
            try {
                if (account.login("User-C")) {
                    Thread.sleep(500);  // simulate watching a video
                    account.logout("User-C");
                }
            } catch (InterruptedException ignored) {

            }
        });

        u1.start();

        Thread.sleep(100);

        u2.start();

        Thread.sleep(100);  // ensure first two log in

        u3.start();

        u1.join();
        u2.join();
        u3.join();
    }
}


class OrderService {
    public static void main() {
        Thread smsThread = new Thread(
                new Runnable() {
                    public void run() {
                        sendSMS();
                    }
                }
        );
        Thread emailThread = new Thread(
                new Runnable() {
                    public void run() {
                        sendEmail();
                    }
                }
        );
        Thread etaThread = new Thread(
                new Runnable() {
                    public void run() {
                        calculateETA();
                    }
                }
        );

        System.out.println("sms task started");
        smsThread.start();

        System.out.println("email task started");
        emailThread.start();

        System.out.println("eta task started");
        etaThread.start();

        try {
            smsThread.join();
            emailThread.join();
            etaThread.join();
            System.out.println("all task finished");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private static void sendSMS() {
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            //
        }
    }

    private static void sendEmail() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            //
        }
    }

    private static String calculateETA() {
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            //
        }
        return "25 minutes";
    }
}

class WithRunnableWay3 {
    public static void main(String[] args) {
        try {
            OrderService.main();
        } catch (Exception e) {
            //
        }
    }
}

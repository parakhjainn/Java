import java.util.concurrent.locks.ReentrantLock;

class SharedResource {
    private boolean isAvailable = false;
    ReentrantLock lock = new ReentrantLock();

    public void produce() {
        try {
            lock.lock();
            System.out.println("Lock acquired by : " + Thread.currentThread().getName());
            isAvailable = true;
            Thread.sleep(4000);
        } catch (Exception e) {

        } finally {
            System.out.println("Lock released by : " + Thread.currentThread().getName());
            lock.unlock();
        }
    }

}

public class ReentrantLockDemo {
    public static void main(String[] args) {
        SharedResource sharedResource = new SharedResource();

        Thread th1 = new Thread(() -> {
            sharedResource.produce();
        });

        Thread th2 = new Thread(() -> {
            sharedResource.produce();
        });

        th1.start();
        th2.start();

    }
}

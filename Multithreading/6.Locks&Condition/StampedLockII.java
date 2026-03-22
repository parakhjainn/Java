import java.util.concurrent.locks.StampedLock;

class StockData {
    private int price = 100;
    private final StampedLock lock = new StampedLock();

    // Writer: updates price
    public void updatePrice(int newPrice) {
        long stamp = lock.writeLock();  // acquire write lock
        try {
            System.out.println("updating price to: " + newPrice + " by " + Thread.currentThread().getName());
            price = newPrice;
        } finally {
            lock.unlockWrite(stamp); // release write lock
        }
    }

    // Reader (Optimistic)
    public void readPrice() {
        long stamp = lock.tryOptimisticRead();
        int value = price;

        try {
            Thread.sleep(4000);
        } catch (Exception e) {
            //
        }

        if (!lock.validate(stamp)) {
            System.out.println("Fallback to read lock");

            stamp = lock.readLock();
            try {
                value = price;
            } finally {
                lock.unlockRead(stamp);
            }
        } else {
            System.out.println("Optimistic read success");
        }

        System.out.println("Price: " + value);
    }
}

public class StampedLockII {
    public static void main(String[] args) throws Exception {
        StockData data = new StockData();

        Thread reader = new Thread(() -> data.readPrice());
        Thread writer = new Thread(() -> data.updatePrice(200));

        reader.start();
        writer.start();
    }
}
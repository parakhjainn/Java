import java.util.concurrent.locks.*;

// Shared stock price data guarded by a ReadWriteLock
class StockData {
    private double price = 100.0;  // initial price
    private final StampedLock lock = new StampedLock();

    // Writer: updates price
    public void updatePrice(double newPrice) {
        long stamp = lock.writeLock();  // acquire write lock
        try {
            System.out.println("updating price to: " + newPrice + " by " +  Thread.currentThread().getName());
            price = newPrice;
        } finally {
            lock.unlockWrite(stamp); // release write lock
        }
    }

    // Reader: reads price
    public void readPrice() {
        long stamp = lock.readLock(); // acquire read lock
        try {
            System.out.println("read price: " + price + " by " +  Thread.currentThread().getName());
        } finally {
            lock.unlockRead(stamp);  // release read lock
        }
    }
}


public class StampedLockI {
    public static void main(String[] args) {
        // Fixed Size Buffer Implementation
        StockData stockData = new StockData();

        // case 1 : all read, output will be instant
        // case 2 : update + read + read, read will wait till update
        Thread th1 = new Thread(() -> {
            try {
//                stockData.readPrice();
                stockData.updatePrice(150);
            } catch (Exception e) {
                // handle exception here
            }
        });

        Thread th2 = new Thread(() -> {
            try {
                stockData.readPrice();
            } catch (Exception e) {
                // handle exception here
            }
        });

        Thread th3 = new Thread(() -> {
            try {
                stockData.readPrice();
            } catch (Exception e) {
                // handle exception here
            }
        });

        th1.start();
        th2.start();
        th3.start();
    }
}

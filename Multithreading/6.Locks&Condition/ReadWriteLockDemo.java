import java.util.concurrent.locks.*;

// Shared stock price data guarded by a ReadWriteLock
class StockData {
    private double price = 100.0;  // initial price
    private final ReadWriteLock lock = new ReentrantReadWriteLock();

    // Writer: updates price
    public void updatePrice(double newPrice) {
        lock.writeLock().lock();  // acquire write lock
        try {
            System.out.println("updating price to: " + newPrice + " by " +  Thread.currentThread().getName());
            price = newPrice;
        } finally {
            lock.writeLock().unlock(); // release write lock
        }
    }

    // Reader: reads price
    public void readPrice() {
        lock.readLock().lock();   // acquire read lock
        try {
            System.out.println("read price: " + price + " by " +  Thread.currentThread().getName());
        } finally {
            lock.readLock().unlock();  // release read lock
        }
    }
}


public class ReadWriteLockDemo {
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

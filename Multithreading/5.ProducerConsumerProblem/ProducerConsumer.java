import java.util.LinkedList;
import java.util.Queue;

class SharedResource {
    Queue<Integer> sharedBuffer;
    int bufferSize;

    public SharedResource(int bufferSize) {
        sharedBuffer = new LinkedList<>();
        this.bufferSize = bufferSize;
    }

    public synchronized void produce(int item) throws Exception{
        // If buffer is full, wait for the consumer to consume items
        while (sharedBuffer.size() == bufferSize) {
            System.out.println("Buffer is full, producer is waiting for consumer");
            wait();
        }
        sharedBuffer.add(item);
        System.out.println("Produced : " + item);
        // Notify the consumer that there are items to consume now
        notify();
    }

    public synchronized int consume() throws Exception{
        // If buffer is empty, wait for the producer to produce items
        while (sharedBuffer.isEmpty()) {
            System.out.println("Buffer is empty, consumer is waiting for producer");
            wait();
        }
        int item = sharedBuffer.poll();
        System.out.println("Consumed : " + item);
        // Notify the consumer that there are items to consume now
        notify();
        return item;
    }
}

public class ProducerConsumer {
    public static void main(String[] args) {
        // Fixed Size Buffer Implementation
        SharedResource sharedBuffer = new SharedResource(3);

        Thread producerThread = new Thread(() -> {
            try {
                for(int i = 1; i <= 6; i++) {
                    sharedBuffer.produce(i);
                }
            } catch (Exception e) {
                // handle exception here
            }
        });

        Thread consumerThread = new Thread(() -> {
            try {
                for(int i = 1; i <= 6; i++) {
                    sharedBuffer.consume();
                }
            } catch (Exception e) {
                // handle exception here
            }
        });

        producerThread.start();
        consumerThread.start();
    }
}

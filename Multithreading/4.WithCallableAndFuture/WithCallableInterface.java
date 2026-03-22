import java.util.concurrent.*;

class SMSRunnable implements Runnable {

    public void run() {
        try {
            Thread.sleep(3000);
            System.out.println("sms sent using thread");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

class EmailRunnable implements Runnable {

    public void run() {
        try {
            Thread.sleep(2000);
            System.out.println("email sent using thread");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

class ETACallable implements Callable<String> {

    @Override
    public String call() throws Exception {
        try {
            Thread.sleep(4000);
            System.out.println("eta calculated using thread");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return "25 minutes";
    }
}

class WithCallableInterface {
    public static void main() {
        Thread smsThread = new Thread(new SMSRunnable());
        Thread emailThread = new Thread(new EmailRunnable());
        
        // Wrong way :- Error
        // Thread etaThread = new Thread(new ETACallable<String>());
        // Correct way :- FutureTask
        FutureTask<String> etaRunnable = new FutureTask<>(new ETACallable());
        Thread etaThread = new Thread(etaRunnable);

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
            
            System.out.println("eta calculated : " + etaRunnable.get());

            System.out.println("all task finished");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

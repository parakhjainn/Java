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

class ETARunnable implements Runnable {

    public void run() {
        try {
            Thread.sleep(4000);
            System.out.println("eta calculated using thread : 25 minutes");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

class WithRunnableInterface {
    public static void main() {
        Thread smsThread = new Thread(new SMSRunnable());
        Thread emailThread = new Thread(new EmailRunnable());
        Thread etaThread = new Thread(new ETARunnable());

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
}

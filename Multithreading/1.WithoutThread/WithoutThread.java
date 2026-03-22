class OrderService {
    public static void main() {
        System.out.println("placing an order");

        sendSMS();
        System.out.println("sms sent");

        sendEmail();
        System.out.println("email sent");

        String eta = calculateETA();
        System.out.println("eta : " + eta);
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

class WithoutThread {
    public static void main(String[] args) {
        try {
            OrderService.main();
        } catch (Exception e) {
            //
        }
    }
}
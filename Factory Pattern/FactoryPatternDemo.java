// ==========================================================
// FACTORY PATTERN DEMO
// Bagian 1  : Factory Method
// Bagian 2  : Abstract Factory
// Semua dalam 1 file
// ==========================================================

public class FactoryPatternDemo {

    // ==========================================================
    // =================== BAGIAN 1 =============================
    // ================= Factory Method =========================
    // ==========================================================

    // Product Interface
    interface Notification {
        void send(String message);
    }

    // Concrete Product 1
    static class EmailNotification implements Notification {
        @Override
        public void send(String message) {
            System.out.println("Sending EMAIL: " + message);
        }
    }

    // Concrete Product 2
    static class SMSNotification implements Notification {
        @Override
        public void send(String message) {
            System.out.println("Sending SMS: " + message);
        }
    }

    // Factory Class
    static class NotificationFactory {

        // Factory Method (static)
        public static Notification createNotification(String type) {

            if (type.equalsIgnoreCase("email")) {
                return new EmailNotification();
            } 
            else if (type.equalsIgnoreCase("sms")) {
                return new SMSNotification();
            } 
            else {
                throw new IllegalArgumentException("Unknown notification type");
            }
        }
    }


    // ==========================================================
    // =================== BAGIAN 2 =============================
    // ================= Abstract Factory =======================
    // ==========================================================

    // Abstract Product A
    interface PaymentValidator {
        boolean validate(double amount);
    }

    // Abstract Product B
    interface PaymentProcessor {
        void process(double amount);
    }

    // Abstract Factory
    interface PaymentFactory {
        PaymentValidator createValidator();
        PaymentProcessor createProcessor();
    }

    // ================= WEB FAMILY =================

    static class WebValidator implements PaymentValidator {
        @Override
        public boolean validate(double amount) {
            System.out.println("Web validation for amount: " + amount);
            return amount > 0;
        }
    }

    static class WebProcessor implements PaymentProcessor {
        @Override
        public void process(double amount) {
            System.out.println("Processing WEB payment: " + amount);
        }
    }

    static class WebPaymentFactory implements PaymentFactory {
        @Override
        public PaymentValidator createValidator() {
            return new WebValidator();
        }

        @Override
        public PaymentProcessor createProcessor() {
            return new WebProcessor();
        }
    }

    // ================= MOBILE FAMILY =================

    static class MobileValidator implements PaymentValidator {
        @Override
        public boolean validate(double amount) {
            System.out.println("Mobile validation with OTP for amount: " + amount);
            return amount > 0;
        }
    }

    static class MobileProcessor implements PaymentProcessor {
        @Override
        public void process(double amount) {
            System.out.println("Processing MOBILE payment: " + amount);
        }
    }

    static class MobilePaymentFactory implements PaymentFactory {
        @Override
        public PaymentValidator createValidator() {
            return new MobileValidator();
        }

        @Override
        public PaymentProcessor createProcessor() {
            return new MobileProcessor();
        }
    }


    // ==========================================================
    // ========================= MAIN ===========================
    // ==========================================================

    public static void main(String[] args) {

        System.out.println("=== FACTORY METHOD DEMO ===");

        // Client tidak tahu concrete class
        Notification email = NotificationFactory.createNotification("email");
        email.send("Hello via Email!");

        Notification sms = NotificationFactory.createNotification("sms");
        sms.send("Hello via SMS!");


        System.out.println("\n=== ABSTRACT FACTORY DEMO ===");

        // Client memilih family (Web)
        PaymentFactory webFactory = new WebPaymentFactory();
        runPayment(webFactory, 500.0);

        System.out.println();

        // Client memilih family (Mobile)
        PaymentFactory mobileFactory = new MobilePaymentFactory();
        runPayment(mobileFactory, 1000.0);
    }

    // Helper method agar client tidak banyak if-else
    private static void runPayment(PaymentFactory factory, double amount) {

        PaymentValidator validator = factory.createValidator();
        PaymentProcessor processor = factory.createProcessor();

        if (validator.validate(amount)) {
            processor.process(amount);
        } else {
            System.out.println("Payment validation failed.");
        }
    }
}
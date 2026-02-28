public class CoffeeDecoratorDemo {

    // ================================
    // 1. Component Interface
    // ================================
    interface Beverage {
        String getDescription();
        double cost();
    }

    // ================================
    // 2. Concrete Component
    // ================================
    static class BasicCoffee implements Beverage {

        @Override
        public String getDescription() {
            return "Basic Coffee";
        }

        @Override
        public double cost() {
            return 15000.0;
        }
    }

    // ================================
    // 3. Abstract Decorator
    // ================================
    static abstract class BeverageDecorator implements Beverage {
        protected Beverage beverage;

        public BeverageDecorator(Beverage beverage) {
            this.beverage = beverage;
        }

        @Override
        public String getDescription() {
            return beverage.getDescription();
        }

        @Override
        public double cost() {
            return beverage.cost();
        }
    }

    // ================================
    // 4. Concrete Decorators
    // ================================

    static class Milk extends BeverageDecorator {

        public Milk(Beverage beverage) {
            super(beverage);
        }

        @Override
        public String getDescription() {
            return beverage.getDescription() + ", Milk";
        }

        @Override
        public double cost() {
            return beverage.cost() + 3000.0;
        }
    }

    static class Sugar extends BeverageDecorator {

        public Sugar(Beverage beverage) {
            super(beverage);
        }

        @Override
        public String getDescription() {
            return beverage.getDescription() + ", Sugar";
        }

        @Override
        public double cost() {
            return beverage.cost() + 2000.0;
        }
    }

    static class Chocolate extends BeverageDecorator {

        public Chocolate(Beverage beverage) {
            super(beverage);
        }

        @Override
        public String getDescription() {
            return beverage.getDescription() + ", Chocolate";
        }

        @Override
        public double cost() {
            return beverage.cost() + 5000.0;
        }
    }

    // ================================
    // 5. Main Method
    // ================================
    public static void main(String[] args) {

        // Basic Coffee
        Beverage coffee1 = new BasicCoffee();
        System.out.println(coffee1.getDescription() + " = Rp " + coffee1.cost());

        // Basic Coffee + Milk
        Beverage coffee2 = new Milk(new BasicCoffee());
        System.out.println(coffee2.getDescription() + " = Rp " + coffee2.cost());

        // Basic Coffee + Milk + Sugar
        Beverage coffee3 = new Sugar(new Milk(new BasicCoffee()));
        System.out.println(coffee3.getDescription() + " = Rp " + coffee3.cost());

        // Basic Coffee + Milk + Sugar + Chocolate
        Beverage coffee4 = new Chocolate(
                                new Sugar(
                                    new Milk(
                                        new BasicCoffee()
                                    )
                                )
                            );
        System.out.println(coffee4.getDescription() + " = Rp " + coffee4.cost());
    }
}
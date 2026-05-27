public class Main {
    public static void main(String[] args) {
        int espressoPerDay = 50;
        int americanoPerDay = 40;
        int cappuccinoPerDay = 30;
        int lattePerDay = 20;
        int mochaPerDay = 10;
        int days = 100;

        AbstractCoffeeMachineFactory[] factories = {
                new DelonghiFactory(),
                new PhilipsFactory(),
                new SaecoFactory()
        };

        double bestProfit = Double.NEGATIVE_INFINITY;
        String bestManufacturer = "";

        for (AbstractCoffeeMachineFactory factory : factories) {
            CoffeeBusiness business = new CoffeeBusiness(factory);
            double profit = business.calculateProfit(
                    espressoPerDay, americanoPerDay, cappuccinoPerDay, lattePerDay, mochaPerDay, days
            );
            System.out.println(factory.getClass().getSimpleName() + ": " + profit + " грн");
            if (profit > bestProfit) {
                bestProfit = profit;
                bestManufacturer = factory.getClass().getSimpleName();
            }
        }

        System.out.println("\nНайвигідніший виробник кавової машини: " +
                bestManufacturer + " з прибутком " + bestProfit + " грн");
    }
}
public class CoffeeBusiness {
    private final AbstractCoffeeMachineFactory factory;

    public CoffeeBusiness(AbstractCoffeeMachineFactory factory) {
        this.factory = factory;
    }

    public double calculateProfit(int espressoPerDay, int americanoPerDay,
                                  int cappuccinoPerDay, int lattePerDay,
                                  int mochaPerDay, int days) {
        double drinksProfitPerDay = 0;
        drinksProfitPerDay += espressoPerDay * factory.createEspresso().getProfit();
        drinksProfitPerDay += americanoPerDay * factory.createAmericano().getProfit();
        drinksProfitPerDay += cappuccinoPerDay * factory.createCappuccino().getProfit();
        drinksProfitPerDay += lattePerDay * factory.createLatte().getProfit();
        drinksProfitPerDay += mochaPerDay * factory.createMocha().getProfit();

        return drinksProfitPerDay * days
                - factory.getMachinePrice()
                - factory.getMaintenancePerDay() * days;
    }
}
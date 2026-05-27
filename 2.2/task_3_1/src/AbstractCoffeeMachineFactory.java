public abstract class AbstractCoffeeMachineFactory {
    protected double machinePrice;
    protected double maintenancePerDay;

    protected double espressoMultiplier;
    protected double americanoMultiplier;
    protected double cappuccinoMultiplier;
    protected double latteMultiplier;
    protected double mochaMultiplier;

    public CoffeeDrink createEspresso() {
        return new CoffeeDrink(CoffeeType.ESPRESSO, espressoMultiplier);
    }

    public CoffeeDrink createAmericano() {
        return new CoffeeDrink(CoffeeType.AMERICANO, americanoMultiplier);
    }

    public CoffeeDrink createCappuccino() {
        return new CoffeeDrink(CoffeeType.CAPPUCCINO, cappuccinoMultiplier);
    }

    public CoffeeDrink createLatte() {
        return new CoffeeDrink(CoffeeType.LATTE, latteMultiplier);
    }

    public CoffeeDrink createMocha() {
        return new CoffeeDrink(CoffeeType.MOCHA, mochaMultiplier);
    }

    public double getMachinePrice() { return machinePrice; }
    public double getMaintenancePerDay() { return maintenancePerDay; }
}
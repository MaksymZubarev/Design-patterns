public class PhilipsFactory extends AbstractCoffeeMachineFactory {
    public PhilipsFactory() {
        machinePrice = 60_000;
        maintenancePerDay = 250;
        espressoMultiplier = 0.9;
        americanoMultiplier = 1.0;
        cappuccinoMultiplier = 1.1;
        latteMultiplier = 1.05;
        mochaMultiplier = 1.0;
    }
}
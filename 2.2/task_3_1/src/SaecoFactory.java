public class SaecoFactory extends AbstractCoffeeMachineFactory {
    public SaecoFactory() {
        machinePrice = 55_000;
        maintenancePerDay = 220;
        espressoMultiplier = 1.2;
        americanoMultiplier = 1.0;
        cappuccinoMultiplier = 0.95;
        latteMultiplier = 1.1;
        mochaMultiplier = 0.9;
    }
}
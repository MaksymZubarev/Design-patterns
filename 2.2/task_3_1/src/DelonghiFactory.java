public class DelonghiFactory extends AbstractCoffeeMachineFactory {
    public DelonghiFactory() {
        machinePrice = 50_000;
        maintenancePerDay = 200;
        espressoMultiplier = 1.0;
        americanoMultiplier = 1.1;
        cappuccinoMultiplier = 1.05;
        latteMultiplier = 1.0;
        mochaMultiplier = 1.2;
    }
}
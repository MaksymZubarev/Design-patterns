public class CarSimulator {
    private CarBuilder builder;

    public CarSimulator() {
        this.builder = new CarBuilder();
    }

    public void runSimulation() {
        Car car = builder.buildCar();
        car.drive();
    }
}

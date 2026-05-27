public class Engine implements CloneableComponent {
    private int horsepower;
    private double volume;
    private int torque;
    private FuelType fuelType;

    public Engine(int horsepower, double volume, int torque, FuelType fuelType) {
        this.horsepower = horsepower;
        this.volume = volume;
        this.torque = torque;
        this.fuelType = fuelType;
    }

    @Override
    public Engine clone() {
        return new Engine(this.horsepower, this.volume, this.torque, this.fuelType);
    }

    @Override
    public String toString() {
        return "Engine{" +
                "hp=" + horsepower +
                ", volume=" + volume +
                ", torque=" + torque +
                ", fuelType=" + fuelType +
                '}';
    }
}
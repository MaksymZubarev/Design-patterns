public class EngineBuilder {
    private int hp;
    private double volume;
    private int torque;
    private FuelType fuelType;

    public EngineBuilder setHorsepower(int hp) { this.hp = hp; return this; }
    public EngineBuilder setVolume(double volume) { this.volume = volume; return this; }
    public EngineBuilder setTorque(int torque) { this.torque = torque; return this; }
    public EngineBuilder setFuelType(FuelType fuelType) { this.fuelType = fuelType; return this; }

    public Engine build() { return new Engine(hp, volume, torque, fuelType); }
}
public class CarBuilder {
    private Car car = new Car();

    public CarBuilder setBody(BodyType bodyType) {
        car.setBodyType(bodyType);
        return this;
    }

    public CarBuilder setEngine(Engine engine) {
        car.setEngine(engine);
        return this;
    }

    public CarBuilder setTransmission(Transmission transmission) {
        car.setTransmission(transmission);
        return this;
    }

    public CarBuilder setWheel(Wheel wheel) {
        car.setWheel(wheel);
        return this;
    }

    public CarBuilder setColor(String color) {
        car.setColor(color);
        return this;
    }

    public Car build() {
        return car;
    }
}
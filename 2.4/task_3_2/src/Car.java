public class Car implements CloneableComponent {
    private BodyType bodyType;
    private Engine engine;
    private Transmission transmission;
    private Wheel wheel;
    private String color;

    public void setBodyType(BodyType bodyType) { this.bodyType = bodyType; }
    public void setEngine(Engine engine) { this.engine = engine; }
    public void setTransmission(Transmission transmission) { this.transmission = transmission; }
    public void setWheel(Wheel wheel) { this.wheel = wheel; }
    public void setColor(String color) { this.color = color; }

    @Override
    public Car clone() {
        Car copy = new Car();
        copy.setBodyType(this.bodyType);
        copy.setEngine(this.engine != null ? this.engine.clone() : null);
        copy.setTransmission(this.transmission != null ? this.transmission.clone() : null);
        copy.setWheel(this.wheel != null ? this.wheel.clone() : null);
        copy.setColor(this.color);
        return copy;
    }

    @Override
    public String toString() {
        return "Car{" +
                "bodyType=" + bodyType +
                ", engine=" + engine +
                ", transmission=" + transmission +
                ", wheel=" + wheel +
                ", color='" + color + '\'' +
                '}';
    }
}
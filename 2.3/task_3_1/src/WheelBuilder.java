public class WheelBuilder {
    private WheelMaterial material;
    private int diameter;

    public WheelBuilder setMaterial(WheelMaterial material) { this.material = material; return this; }
    public WheelBuilder setDiameter(int diameter) { this.diameter = diameter; return this; }

    public Wheel build() { return new Wheel(material, diameter); }
}
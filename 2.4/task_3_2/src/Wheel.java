public class Wheel implements CloneableComponent {
    private WheelMaterial material;
    private int diameter;

    public Wheel(WheelMaterial material, int diameter) {
        this.material = material;
        this.diameter = diameter;
    }

    @Override
    public Wheel clone() {
        return new Wheel(material, diameter);
    }

    @Override
    public String toString() {
        return "Wheel{" +
                "material=" + material +
                ", diameter=" + diameter +
                '}';
    }
}
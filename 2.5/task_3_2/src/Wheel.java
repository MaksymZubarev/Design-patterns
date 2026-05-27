public class Wheel {
    private WheelMaterial material;
    private int diameter;

    public Wheel(WheelMaterial material, int diameter) {
        this.material = material;
        this.diameter = diameter;
    }

    @Override
    public String toString() {
        return "Wheel{" +
                "material=" + material +
                ", diameter=" + diameter +
                '}';
    }
}
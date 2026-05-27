public class Transmission implements CloneableComponent {
    private TransmissionType type;
    private int gears;

    public Transmission(TransmissionType type, int gears) {
        this.type = type;
        this.gears = gears;
    }

    @Override
    public Transmission clone() {
        return new Transmission(this.type, this.gears);
    }

    @Override
    public String toString() {
        return "Transmission{" +
                "type=" + type +
                ", gears=" + gears +
                '}';
    }
}
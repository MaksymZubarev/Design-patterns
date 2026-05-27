public class Transmission {
    private TransmissionType type;
    private int gears;

    public Transmission(TransmissionType type, int gears) {
        this.type = type;
        this.gears = gears;
    }

    @Override
    public String toString() {
        return "Transmission{" +
                "type=" + type +
                ", gears=" + gears +
                '}';
    }
}
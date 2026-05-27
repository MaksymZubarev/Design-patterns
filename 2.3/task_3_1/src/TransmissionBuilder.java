public class TransmissionBuilder {
    private TransmissionType type;
    private int gears;

    public TransmissionBuilder setType(TransmissionType type) { this.type = type; return this; }
    public TransmissionBuilder setGears(int gears) { this.gears = gears; return this; }

    public Transmission build() { return new Transmission(type, gears); }
}
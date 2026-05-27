public class SkodaFactory extends AbstractTransportFactory {
    public Bus createBus() { return new Bus(4_500_000, 25); }
    public Tram createTram() { return new Tram(9_000_000, 8); }
    public Trolleybus createTrolleybus() { return new Trolleybus(6_800_000, 12); }
}
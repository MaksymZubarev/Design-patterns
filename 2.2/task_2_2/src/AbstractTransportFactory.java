public abstract class AbstractTransportFactory {
    public abstract Bus createBus();
    public abstract Tram createTram();
    public abstract Trolleybus createTrolleybus();

    public long calculateTotalCost(int buses, int trams, int trolleys, long kilometers) {
        long total = 0;
        for (int i = 0; i < buses; i++) total += createBus().totalCost(kilometers);
        for (int i = 0; i < trams; i++) total += createTram().totalCost(kilometers);
        for (int i = 0; i < trolleys; i++) total += createTrolleybus().totalCost(kilometers);
        return total;
    }
}
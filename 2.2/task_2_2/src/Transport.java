public abstract class Transport {
    protected int purchasePrice;
    protected int costPerKm;

    public Transport(int purchasePrice, int costPerKm) {
        this.purchasePrice = purchasePrice;
        this.costPerKm = costPerKm;
    }

    public long totalCost(long kilometers) {
        return purchasePrice + kilometers * costPerKm;
    }
}
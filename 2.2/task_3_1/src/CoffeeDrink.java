public class CoffeeDrink {
    private final CoffeeType type;
    private final double adjustedCostPrice;

    public CoffeeDrink(CoffeeType type, double multiplier) {
        this.type = type;
        this.adjustedCostPrice = type.getCostPrice() * multiplier;
    }

    public double getProfit() {
        return type.getSalePrice() - adjustedCostPrice;
    }

    public void serve() {
        System.out.printf("Serving %s: cost=%.2f, price=%.2f, profit=%.2f\n",
                type.getName(), adjustedCostPrice, type.getSalePrice(), getProfit());
    }
}
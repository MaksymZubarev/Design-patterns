public class CoffeeDrink {
    private final CoffeeType type;

    public CoffeeDrink(CoffeeType type) {
        this.type = type;
    }

    public double getProfit() {
        return type.getSalePrice() - type.getCostPrice();
    }

    public void serve() {
        System.out.printf("Serving %s: cost=%.2f, price=%.2f, profit=%.2f\n",
                type.getName(), type.getCostPrice(), type.getSalePrice(), getProfit());
    }
}
public enum CoffeeType {
    ESPRESSO("Espresso", 10.0, 30.0),
    AMERICANO("Americano", 12.0, 35.0),
    CAPPUCCINO("Cappuccino", 15.0, 40.0),
    LATTE("Latte", 18.0, 45.0),
    MOCHA("Mocha", 20.0, 50.0); // новий напій

    private final String name;
    private final double costPrice;
    private final double salePrice;

    CoffeeType(String name, double costPrice, double salePrice) {
        this.name = name;
        this.costPrice = costPrice;
        this.salePrice = salePrice;
    }

    public String getName() { return name; }
    public double getCostPrice() { return costPrice; }
    public double getSalePrice() { return salePrice; }
}
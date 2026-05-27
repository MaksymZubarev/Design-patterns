public class Main {
    public static void main(String[] args) {
        CoffeeShop shop = new CoffeeShop();

        shop.sellDrink(CoffeeType.ESPRESSO);
        shop.sellDrink(CoffeeType.AMERICANO);
        shop.sellDrink(CoffeeType.CAPPUCCINO);
        shop.sellDrink(CoffeeType.LATTE);
        shop.sellDrink(CoffeeType.MOCHA);

        double profit = shop.calculateProfit();
        System.out.printf("Total profit: %.2f\n", profit);
    }
}
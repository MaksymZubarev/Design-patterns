public class CoffeeFactory {
    public static CoffeeDrink createCoffee(CoffeeType type) {
        return new CoffeeDrink(type);
    }
}
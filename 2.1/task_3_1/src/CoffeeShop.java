import java.util.ArrayList;
import java.util.List;

public class CoffeeShop {
    private final List<CoffeeDrink> soldDrinks = new ArrayList<>();

    public void sellDrink(CoffeeType type) {
        CoffeeDrink drink = CoffeeFactory.createCoffee(type);
        drink.serve();
        soldDrinks.add(drink);
    }

    public double calculateProfit() {
        return soldDrinks.stream().mapToDouble(CoffeeDrink::getProfit).sum();
    }
}
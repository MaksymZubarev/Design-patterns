import java.util.List;

public class Car {
    private Engine engine;
    private List<Wheel> wheels;

    public Car(Engine engine, List<Wheel> wheels) {
        this.engine = engine;
        this.wheels = wheels;
    }

    public void drive() {
        System.out.println("Car is driving with " + engine.getHorsepower() + " HP.");
    }
}

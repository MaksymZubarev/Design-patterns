import java.util.ArrayList;
import java.util.List;

public class CarBuilder {
    public Car buildCar() {
        Engine engine = new Engine(200, "Petrol");
        List<Wheel> wheels = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            wheels.add(new Wheel("Sport", 18));
        }
        return new Car(engine, wheels);
    }
}

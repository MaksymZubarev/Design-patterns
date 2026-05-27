public class Director {

    private static Director instance;

    private Director() {}

    public static Director getInstance() {
        if (instance == null) {
            instance = new Director();
        }
        return instance;
    }

    public Car buildSedan() {
        Engine engine = new EngineBuilder()
                .setHorsepower(150)
                .setVolume(1.8)
                .setTorque(250)
                .setFuelType(FuelType.PETROL)
                .build();

        Transmission transmission = new TransmissionBuilder()
                .setType(TransmissionType.AUTOMATIC)
                .setGears(6)
                .build();

        Wheel wheel = new WheelBuilder()
                .setMaterial(WheelMaterial.ALLOY)
                .setDiameter(16)
                .build();

        return new CarBuilder()
                .setBody(new BodyBuilder().setBodyType(BodyType.SEDAN).build())
                .setEngine(engine)
                .setTransmission(transmission)
                .setWheel(wheel)
                .setColor(new ColorBuilder().setColor("Black").build())
                .build();
    }

    public Car buildSUV() {
        Engine engine = new EngineBuilder()
                .setHorsepower(250)
                .setVolume(2.5)
                .setTorque(400)
                .setFuelType(FuelType.DIESEL)
                .build();

        Transmission transmission = new TransmissionBuilder()
                .setType(TransmissionType.AUTOMATIC)
                .setGears(8)
                .build();

        Wheel wheel = new WheelBuilder()
                .setMaterial(WheelMaterial.ALLOY)
                .setDiameter(18)
                .build();

        return new CarBuilder()
                .setBody(new BodyBuilder().setBodyType(BodyType.SUV).build())
                .setEngine(engine)
                .setTransmission(transmission)
                .setWheel(wheel)
                .setColor(new ColorBuilder().setColor("White").build())
                .build();
    }

    public Car buildSportsCar() {
        Engine engine = new EngineBuilder()
                .setHorsepower(400)
                .setVolume(3.5)
                .setTorque(500)
                .setFuelType(FuelType.PETROL)
                .build();

        Transmission transmission = new TransmissionBuilder()
                .setType(TransmissionType.MANUAL)
                .setGears(6)
                .build();

        Wheel wheel = new WheelBuilder()
                .setMaterial(WheelMaterial.ALLOY)
                .setDiameter(19)
                .build();

        return new CarBuilder()
                .setBody(new BodyBuilder().setBodyType(BodyType.COUPE).build())
                .setEngine(engine)
                .setTransmission(transmission)
                .setWheel(wheel)
                .setColor(new ColorBuilder().setColor("Red").build())
                .build();
    }
}
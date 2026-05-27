public class PrototypeTesting {
    public static void main(String[] args) {
        Director director = new Director();

        Car sedan = director.buildSedan();
        Car suv = director.buildSUV();

        Car sedanClone = sedan.clone();
        sedanClone.setColor("Blue"); // змінимо колір

        System.out.println("Original Sedan: " + sedan);
        System.out.println("Cloned Sedan (modified): " + sedanClone);

        Car suvClone = suv.clone();
        suvClone.setWheel(new Wheel(WheelMaterial.STEEL, 17)); // змінимо колеса

        System.out.println("Original SUV: " + suv);
        System.out.println("Cloned SUV (modified): " + suvClone);
    }
}
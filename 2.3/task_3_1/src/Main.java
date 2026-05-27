public class Main {
    public static void main(String[] args) {
        Director director = new Director();

        Car sedan = director.buildSedan();
        Car suv = director.buildSUV();
        Car sportsCar = director.buildSportsCar();

        System.out.println(sedan);
        System.out.println(suv);
        System.out.println(sportsCar);
    }
}
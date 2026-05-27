public class Main {
    public static void main(String[] args) {

        Director director = Director.getInstance();

        Car sedan = director.buildSedan();
        Car suv = director.buildSUV();
        Car sportsCar = director.buildSportsCar();

        System.out.println(sedan);
        System.out.println(suv);
        System.out.println(sportsCar);

        Director anotherDirector = Director.getInstance();
        System.out.println("Director objects are the same: " + (director == anotherDirector));
    }
}

public class PrototypeTesting {
    public static void main(String[] args) {
        Equation eq1 = new Equation(2, 1);
        QuadraticEquation eq2 = new QuadraticEquation(1, -3, 2);
        BiQuadraticEquation eq3 = new BiQuadraticEquation(1, -5, 4);

        Equation copyEq1 = eq1.clone();
        QuadraticEquation copyEq2 = eq2.clone();
        BiQuadraticEquation copyEq3 = eq3.clone();

        System.out.println("Original: " + eq1 + " | Clone: " + copyEq1);
        System.out.println("Original: " + eq2 + " | Clone: " + copyEq2);
        System.out.println("Original: " + eq3 + " | Clone: " + copyEq3);

        System.out.println("\n=== Testing solve() on clones ===");
        System.out.println("Clone Eq1 solutions: " + copyEq1.solve());
        System.out.println("Clone Eq2 solutions: " + copyEq2.solve());
        System.out.println("Clone Eq3 solutions: " + copyEq3.solve());

        System.out.println("\n=== Testing solve() on originals ===");
        System.out.println("Original Eq1 solutions: " + eq1.solve());
        System.out.println("Original Eq2 solutions: " + eq2.solve());
        System.out.println("Original Eq3 solutions: " + eq3.solve());
    }
}

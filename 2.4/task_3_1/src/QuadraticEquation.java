import java.util.*;

public class QuadraticEquation extends Equation {
    protected double a;

    public QuadraticEquation(double a, double b, double c) {
        super(b, c);
        this.a = a;
    }

    @Override
    public QuadraticEquation clone() {
        return new QuadraticEquation(this.a, this.b, this.c);
    }

    @Override
    public List<Double> solve() {
        List<Double> solutions = new ArrayList<>();
        if (a == 0) {
            Equation neq = new Equation(b, c);
            return neq.solve();
        }
        double D = b*b - 4*a*c;
        if (D < 0) return solutions;
        if (D == 0) {
            solutions.add(-b / (2*a));
        } else {
            solutions.add((-b + Math.sqrt(D)) / (2*a));
            solutions.add((-b - Math.sqrt(D)) / (2*a));
        }
        return solutions;
    }

    @Override
    public String toString() {
        return String.format("%sx^2 + %sx + %s = 0", a, b, c);
    }
}
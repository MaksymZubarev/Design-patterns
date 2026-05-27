import java.util.*;

public class BiQuadraticEquation extends Equation {
    protected double a;

    public BiQuadraticEquation(double a, double b, double c) {
        super(b, c);
        this.a = a;
    }

    @Override
    public BiQuadraticEquation clone() {
        return new BiQuadraticEquation(this.a, this.b, this.c);
    }

    @Override
    public List<Double> solve() {
        List<Double> solutions = new ArrayList<>();
        if (a == 0) {
            QuadraticEquation neq = new QuadraticEquation(b, 0, c);
            return neq.solve();
        }
        double D = b*b - 4*a*c;
        if (D < 0) return solutions;
        if (D == 0) {
            double y = -b / (2*a);
            if (y == 0) solutions.add(Math.sqrt(y));
            else if (y > 0) {
                solutions.add(Math.sqrt(y));
                solutions.add(-Math.sqrt(y));
            }
        } else {
            double y1 = (-b + Math.sqrt(D)) / (2*a);
            double y2 = (-b - Math.sqrt(D)) / (2*a);
            if (y1 == 0) solutions.add(Math.sqrt(y1));
            else if (y1 > 0) {
                solutions.add(Math.sqrt(y1));
                solutions.add(-Math.sqrt(y1));
            }
            if (y2 == 0) solutions.add(Math.sqrt(y2));
            else if (y2 > 0) {
                solutions.add(Math.sqrt(y2));
                solutions.add(-Math.sqrt(y2));
            }
        }
        return solutions;
    }

    @Override
    public String toString() {
        return String.format("%sx^4 + %sx^2 + %s = 0", a, b, c);
    }
}
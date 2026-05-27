import java.util.*;

public class Equation {
    protected double b;
    protected double c;

    public Equation(double b, double c) {
        this.b = b;
        this.c = c;
    }

    public List<Double> solve() {
        List<Double> solutions = new ArrayList<>();
        if (b == 0 && c == 0) {
            // Нескінченні розв’язки — позначимо спеціальним значенням null
            solutions.add(null);
        } else if (b == 0) {
            // Жодних розв’язків — повертаємо порожній список
            return solutions;
        } else {
            solutions.add(-c / b);
        }
        return solutions;
    }

    @Override
    public String toString() {
        return String.format("%sx + %s = 0", b, c);
    }
}
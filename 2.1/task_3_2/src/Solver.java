import java.io.*;
import java.util.*;

public class Solver {
    public static void main(String[] args) throws IOException {
        String[] files = {"input01.txt", "input02.txt", "input03.txt"};

        for (String file : files) {
            System.out.println("=== Processing " + file + " ===");
            processFile(file);
            System.out.println();
        }
    }

    private static void processFile(String filename) throws IOException {
        List<Equation> equations = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split("\\s+");
                double[] coeffs = Arrays.stream(parts)
                        .filter(s -> !s.isBlank())
                        .mapToDouble(Double::parseDouble)
                        .toArray();

                Equation eq;
                if (coeffs.length == 2) {
                    eq = new Equation(coeffs[0], coeffs[1]);
                } else if (coeffs.length == 3) {
                    eq = new QuadraticEquation(coeffs[0], coeffs[1], coeffs[2]);
                } else if (coeffs.length == 5) {
                    eq = new BiQuadraticEquation(coeffs[0], coeffs[2], coeffs[4]);
                } else {
                    throw new IllegalArgumentException("Unsupported equation format: " + line);
                }
                equations.add(eq);
            }
        }

        List<String> noSolutions = new ArrayList<>();
        List<String> oneSolution = new ArrayList<>();
        List<String> twoSolutions = new ArrayList<>();
        List<String> threeSolutions = new ArrayList<>();
        List<String> fourSolutions = new ArrayList<>();
        List<String> infiniteSolutions = new ArrayList<>();

        List<Double> singleRoots = new ArrayList<>();

        for (Equation eq : equations) {
            List<Double> roots = eq.solve();

            if (roots.isEmpty()) {
                noSolutions.add(eq.toString());
            } else if (roots.size() == 1 && roots.get(0) == null) {
                infiniteSolutions.add(eq.toString());
            } else if (roots.size() == 1) {
                oneSolution.add(eq.toString() + " => " + roots);
                singleRoots.add(roots.get(0));
            } else if (roots.size() == 2) {
                twoSolutions.add(eq.toString() + " => " + roots);
            } else if (roots.size() == 3) {
                threeSolutions.add(eq.toString() + " => " + roots);
            } else if (roots.size() == 4) {
                fourSolutions.add(eq.toString() + " => " + roots);
            }
        }

        System.out.println("No solutions (" + noSolutions.size() + " equations):");
        noSolutions.forEach(System.out::println);

        System.out.println("\nOne solution (" + oneSolution.size() + " equations):");
        oneSolution.forEach(System.out::println);

        System.out.println("\nTwo solutions (" + twoSolutions.size() + " equations):");
        twoSolutions.forEach(System.out::println);

        System.out.println("\nThree solutions (" + threeSolutions.size() + " equations):");
        threeSolutions.forEach(System.out::println);

        System.out.println("\nFour solutions (" + fourSolutions.size() + " equations):");
        fourSolutions.forEach(System.out::println);

        System.out.println("\nInfinite solutions (" + infiniteSolutions.size() + " equations):");
        infiniteSolutions.forEach(System.out::println);

        if (!singleRoots.isEmpty()) {
            double minRoot = Collections.min(singleRoots);
            double maxRoot = Collections.max(singleRoots);
            System.out.println("\nSmallest single root: " + minRoot);
            System.out.println("Largest single root: " + maxRoot);
        }
    }
}
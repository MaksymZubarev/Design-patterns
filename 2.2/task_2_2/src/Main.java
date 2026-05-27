public class Main {
    public static void main(String[] args) {
        int A = 10;
        int T = 5;
        int Tr = 8;
        long N = 200_000;

        AbstractTransportFactory[] factories = {
                new VolvoFactory(),
                new SkodaFactory(),
                new HyundaiFactory()
        };

        long bestCost = Long.MAX_VALUE;
        String bestManufacturer = "";

        for (AbstractTransportFactory factory : factories) {
            long total = factory.calculateTotalCost(A, T, Tr, N);
            System.out.println(factory.getClass().getSimpleName() + ": " + total + " грн");
            if (total < bestCost) {
                bestCost = total;
                bestManufacturer = factory.getClass().getSimpleName();
            }
        }

        System.out.println("\nНайвигідніший контракт: " + bestManufacturer +
                " із витратами " + bestCost + " грн");
    }
}
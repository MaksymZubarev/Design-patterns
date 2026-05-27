public class Main {
    public static void main(String[] args) {
        String result = new CustomStringBuilder()
                .append("Це")
                .append(" - робота")
                .insert(5, "виконана ")
                .build();

        System.out.println(result);
    }
}
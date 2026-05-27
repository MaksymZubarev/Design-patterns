public interface StringBuilderBuilder {
    StringBuilderBuilder append(String text);
    StringBuilderBuilder insert(int index, String text);
    String build();
}
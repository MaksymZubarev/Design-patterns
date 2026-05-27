public class CustomStringBuilder implements StringBuilderBuilder {
    private String sb;

    public CustomStringBuilder() {
        this.sb = "";
    }

    @Override
    public StringBuilderBuilder append(String text) {
        sb = sb+ text;
        return this;
    }

    @Override
    public StringBuilderBuilder insert(int index, String text) {
        if (index < 0 || index > sb.length()) {
            throw new IndexOutOfBoundsException("Некоректна позиція вставки");
        }
        sb = sb.substring(0, index) + text + sb.substring(index);
        return this;
    }

    @Override
    public String build() {
        return sb;
    }
}
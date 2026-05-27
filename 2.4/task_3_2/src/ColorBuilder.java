public class ColorBuilder {
    private String color;

    public ColorBuilder setColor(String color) { this.color = color; return this; }

    public String build() { return color; }
}
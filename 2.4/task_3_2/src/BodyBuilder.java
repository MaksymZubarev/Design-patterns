public class BodyBuilder {
    private BodyType bodyType;

    public BodyBuilder setBodyType(BodyType bodyType) { this.bodyType = bodyType; return this; }

    public BodyType build() { return bodyType; }
}
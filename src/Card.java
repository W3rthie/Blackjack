import java.util.Objects;

public record Card(String VALUE, char TYPE) {
    public String toString() {
        return VALUE + "-" + TYPE;
    }

    public int getValue() {
        return switch (VALUE) {
            case "A" -> 11;
            case "J", "K", "Q" -> 10;
            default -> Integer.parseInt(VALUE);
        };
    }

    public boolean isAce() {
        return Objects.equals(VALUE, "A");
    }

    public String getImagePath() {
        return "./cards/" + toString() + ".png";
    }
}

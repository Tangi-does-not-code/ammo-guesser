package lat.tangi.ammoguesser.domain;

public record FieldComparison(
        boolean available,
        Boolean same,
        ComparisonDirection direction
) {
    public static FieldComparison unavailable() {
        return new FieldComparison(false, null, null);
    }
}

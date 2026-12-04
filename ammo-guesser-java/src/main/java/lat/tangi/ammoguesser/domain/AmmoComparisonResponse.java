package lat.tangi.ammoguesser.domain;

public record AmmoComparisonResponse(
        String guessName,
        FieldComparison caliber,
        FieldComparison damage,
        FieldComparison penetration,
        FieldComparison fragmentation,
        FieldComparison velocity
) {
}

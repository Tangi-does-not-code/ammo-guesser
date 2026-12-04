package lat.tangi.ammoguesser.service;

import lat.tangi.ammoguesser.domain.AmmoComparisonResponse;
import lat.tangi.ammoguesser.domain.AmmoSnapshot;
import lat.tangi.ammoguesser.domain.ComparisonDirection;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;

class AmmoComparisonServiceTest {

    private final AmmoComparisonService service = new AmmoComparisonService();

    @Test
    void comparesNumericFieldsAndReportsDirection() {
        AmmoSnapshot guess = new AmmoSnapshot(
                "Guess", "5.56x45",
                new BigDecimal("37"),
                new BigDecimal("31"),
                new BigDecimal("40"),
                850
        );
        AmmoSnapshot secret = new AmmoSnapshot(
                "Secret", "5.56x45",
                new BigDecimal("42"),
                new BigDecimal("25"),
                new BigDecimal("44"),
                800
        );

        AmmoComparisonResponse result = service.compare(guess, secret);

        assertEquals(ComparisonDirection.UP, result.damage().direction());
        assertEquals(ComparisonDirection.DOWN, result.penetration().direction());
        assertEquals(ComparisonDirection.UP, result.fragmentation().direction());
        assertEquals(ComparisonDirection.DOWN, result.velocity().direction());
        assertEquals(ComparisonDirection.SAME, result.caliber().direction());
    }

    @Test
    void marksFragmentationUnavailableWhenEitherValueIsMissing() {
        AmmoSnapshot guess = new AmmoSnapshot(
                "Guess", "7.62x51",
                new BigDecimal("80"),
                new BigDecimal("43"),
                null,
                820
        );
        AmmoSnapshot secret = new AmmoSnapshot(
                "Secret", "7.62x51",
                new BigDecimal("75"),
                new BigDecimal("55"),
                new BigDecimal("14"),
                929
        );

        AmmoComparisonResponse result = service.compare(guess, secret);

        assertFalse(result.fragmentation().available());
        assertNull(result.fragmentation().same());
        assertNull(result.fragmentation().direction());
    }
}

package lat.tangi.ammoguesser.service;

import lat.tangi.ammoguesser.domain.AmmoComparisonResponse;
import lat.tangi.ammoguesser.domain.AmmoSnapshot;
import lat.tangi.ammoguesser.domain.ComparisonDirection;
import lat.tangi.ammoguesser.domain.FieldComparison;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class AmmoComparisonService {

    public AmmoComparisonResponse compare(AmmoSnapshot guess, AmmoSnapshot secret) {
        return new AmmoComparisonResponse(
                guess.name(),
                compareText(guess.caliber(), secret.caliber()),
                compareNumber(guess.damage(), secret.damage()),
                compareNumber(guess.penetration(), secret.penetration()),
                compareOptionalNumber(guess.fragmentation(), secret.fragmentation()),
                compareNumber(
                        BigDecimal.valueOf(guess.velocity()),
                        BigDecimal.valueOf(secret.velocity())
                )
        );
    }

    private FieldComparison compareText(String guess, String secret) {
        boolean same = guess.equals(secret);
        return new FieldComparison(
                true,
                same,
                same ? ComparisonDirection.SAME : null
        );
    }

    private FieldComparison compareOptionalNumber(BigDecimal guess, BigDecimal secret) {
        if (guess == null || secret == null) {
            return FieldComparison.unavailable();
        }

        return compareNumber(guess, secret);
    }

    private FieldComparison compareNumber(BigDecimal guess, BigDecimal secret) {
        int comparison = guess.compareTo(secret);

        if (comparison == 0) {
            return new FieldComparison(true, true, ComparisonDirection.SAME);
        }

        return new FieldComparison(
                true,
                false,
                comparison < 0 ? ComparisonDirection.UP : ComparisonDirection.DOWN
        );
    }
}

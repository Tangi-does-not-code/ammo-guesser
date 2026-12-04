package lat.tangi.ammoguesser.domain;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record AmmoComparisonRequest(
        @NotNull @Valid AmmoSnapshot guess,
        @NotNull @Valid AmmoSnapshot secret
) {
}

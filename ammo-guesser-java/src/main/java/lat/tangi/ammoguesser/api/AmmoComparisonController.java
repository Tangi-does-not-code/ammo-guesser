package lat.tangi.ammoguesser.api;

import jakarta.validation.Valid;
import lat.tangi.ammoguesser.domain.AmmoComparisonRequest;
import lat.tangi.ammoguesser.domain.AmmoComparisonResponse;
import lat.tangi.ammoguesser.service.AmmoComparisonService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ammo")
public class AmmoComparisonController {

    private final AmmoComparisonService comparisonService;

    public AmmoComparisonController(AmmoComparisonService comparisonService) {
        this.comparisonService = comparisonService;
    }

    @PostMapping("/compare")
    public AmmoComparisonResponse compare(@Valid @RequestBody AmmoComparisonRequest request) {
        return comparisonService.compare(request.guess(), request.secret());
    }
}

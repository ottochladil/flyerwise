package cz.chladil.flyerwise.promotion;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/promotions")
public class PromotionController {

    private final PromotionService promotionService;

    public PromotionController(PromotionService promotionService) {
        this.promotionService = promotionService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PromotionResponse create(@Valid @RequestBody CreatePromotionRequest request) {
        return promotionService.create(request);
    }

    @GetMapping
    public List<PromotionResponse> findValidOn(@RequestParam(name = "store", required = false) Long storeId, @RequestParam(required = false) LocalDate validOn) {
        return promotionService.findValidOn(storeId, validOn);
    }
}

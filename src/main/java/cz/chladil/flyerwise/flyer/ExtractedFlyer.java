package cz.chladil.flyerwise.flyer;

import java.time.LocalDate;
import java.util.List;

public record ExtractedFlyer(
        LocalDate validFrom,
        LocalDate validTo,
        List<ExtractedItem> items
) {
}

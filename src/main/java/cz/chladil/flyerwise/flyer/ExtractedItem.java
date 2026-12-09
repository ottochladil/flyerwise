package cz.chladil.flyerwise.flyer;

import cz.chladil.flyerwise.product.Unit;

import java.math.BigDecimal;

public record ExtractedItem(
        String name,
        String brand,
        BigDecimal price,
        BigDecimal regularPrice,
        Unit unit,
        BigDecimal packageSize,
        boolean loyaltyCardOnly
) {
}

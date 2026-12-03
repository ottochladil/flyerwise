package cz.chladil.flyerwise.promotion;

import cz.chladil.flyerwise.product.Product;
import cz.chladil.flyerwise.product.Unit;
import cz.chladil.flyerwise.store.Store;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PromotionResponse(
        Long id,
        Long productId,
        String productName,
        Long storeId,
        String storeName,
        BigDecimal price,
        BigDecimal regularPrice,
        BigDecimal unitPrice,
        Unit unit,
        LocalDate validFrom,
        LocalDate validTo,
        boolean loyaltyCardOnly
        ) {

    public static PromotionResponse from(Promotion promotion) {
        Product product = promotion.getProduct();
        Store store = promotion.getStore();
        return new PromotionResponse(
                promotion.getId(),
                product.getId(),
                product.getName(),
                store.getId(),
                store.getName(),
                promotion.getPrice(),
                promotion.getRegularPrice(),
                product.unitPriceFor(promotion.getPrice()),
                product.getUnit(),
                promotion.getValidFrom(),
                promotion.getValidTo(),
                promotion.isLoyaltyCardOnly()
                );
    }
}

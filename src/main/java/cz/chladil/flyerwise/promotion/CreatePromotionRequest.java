package cz.chladil.flyerwise.promotion;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreatePromotionRequest(
        @NotNull Long productId,
        @NotNull Long storeId,
        @NotNull @Positive @Digits(integer = 8, fraction = 2) BigDecimal price,
        @Positive @Digits(integer = 8, fraction = 2) BigDecimal regularPrice,
        @NotNull LocalDate validFrom,
        @NotNull LocalDate validTo,
        Boolean loyaltyCardOnly
        ) {

        public CreatePromotionRequest {
            if (loyaltyCardOnly == null) {
                loyaltyCardOnly = false;
            }
        }

        @AssertTrue(message = "must not be before validFrom")
        public boolean isValidToNotBeforeValidFrom() {
            return validFrom == null || validTo == null || !validTo.isBefore(validFrom);
        }

        @AssertTrue(message = "must be greater than price")
        public boolean isRegularPriceGreaterThanPrice() {
            return regularPrice == null || price == null || regularPrice.compareTo(price) > 0;
        }
}

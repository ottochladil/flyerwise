package cz.chladil.flyerwise.product;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CreateProductRequest(
        @NotBlank @Size(max = 200) String name,
        @Size(max = 100) String brand,
        @Size(max = 100) String category,
        @NotNull Unit unit,
        @NotNull @Positive @Digits(integer = 7, fraction = 3) BigDecimal packageSize
        ) {
}

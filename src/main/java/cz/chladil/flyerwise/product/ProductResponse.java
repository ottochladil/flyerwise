package cz.chladil.flyerwise.product;

import java.math.BigDecimal;

public record ProductResponse(Long id, String name, String brand, String category, Unit unit, BigDecimal packageSize) {

    public static ProductResponse from(Product product) {
        return new ProductResponse(product.getId(), product.getName(), product.getBrand(), product.getCategory(), product.getUnit(), product.getPackageSize());
    }
}

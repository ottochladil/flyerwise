package cz.chladil.flyerwise.product;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String name;

    @Column(length = 100)
    private String brand;

    @Column(length = 100)
    private String category;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Unit unit;

    @Column(nullable = false, precision = 10, scale = 3)
    private BigDecimal packageSize;

    protected Product() {
        // required by JPA
    }

    public Product(String name, String brand, String category, Unit unit, BigDecimal packageSize) {
        this.name = name;
        this.brand = brand;
        this.category = category;
        this.unit = unit;
        this.packageSize = packageSize;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public String getCategory() {
        return category;
    }

    public Unit getUnit() {
        return unit;
    }

    public BigDecimal getPackageSize() {
        return packageSize;
    }

    public BigDecimal unitPriceFor(BigDecimal price) {
        return price.divide(packageSize, 2, RoundingMode.HALF_UP);
    }
}

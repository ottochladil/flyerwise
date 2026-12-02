package cz.chladil.flyerwise.promotion;

import cz.chladil.flyerwise.product.Product;
import cz.chladil.flyerwise.store.Store;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "promotion")
public class Promotion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(precision = 10, scale = 2)
    private BigDecimal regularPrice;

    @Column(nullable = false)
    private LocalDate validFrom;

    @Column(nullable = false)
    private LocalDate validTo;

    @Column(nullable = false)
    private boolean loyaltyCardOnly;

    protected Promotion() {
        // required by JPA
    }

    public Promotion(Product product, Store store, BigDecimal price, BigDecimal regularPrice, LocalDate validFrom, LocalDate validTo, boolean loyaltyCardOnly) {
        this.product = product;
        this.store = store;
        this.price = price;
        this.regularPrice = regularPrice;
        this.validFrom = validFrom;
        this.validTo = validTo;
        this.loyaltyCardOnly = loyaltyCardOnly;
    }

    public Long getId() {
        return id;
    }

    public Product getProduct() {
        return product;
    }

    public Store getStore() {
        return store;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public BigDecimal getRegularPrice() {
        return regularPrice;
    }

    public LocalDate getValidFrom() {
        return validFrom;
    }

    public LocalDate getValidTo() {
        return validTo;
    }

    public boolean isLoyaltyCardOnly() {
        return loyaltyCardOnly;
    }
}

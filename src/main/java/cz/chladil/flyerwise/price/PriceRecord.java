package cz.chladil.flyerwise.price;

import cz.chladil.flyerwise.product.Product;
import cz.chladil.flyerwise.promotion.Promotion;
import cz.chladil.flyerwise.store.Store;
import jakarta.persistence.*;
import org.hibernate.annotations.Immutable;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

@Entity
@Immutable
@Table(name = "price_record")
public class PriceRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "promotion_id")
    private Promotion promotion;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;

    @Column(nullable = false)
    private LocalDate observedOn;

    protected PriceRecord() {
        // required by JPA
    }

    public PriceRecord(Product product, Store store, Promotion promotion, BigDecimal price, BigDecimal unitPrice, LocalDate observedOn) {
        this.product = product;
        this.store = store;
        this.promotion = promotion;
        this.price = price;
        this.unitPrice = unitPrice;
        this.observedOn = observedOn;
    }

}
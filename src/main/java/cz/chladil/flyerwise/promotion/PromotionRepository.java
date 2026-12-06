package cz.chladil.flyerwise.promotion;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface PromotionRepository extends JpaRepository<Promotion, Long> {

    @Query("""
            SELECT p FROM Promotion p
            JOIN FETCH p.product
            JOIN FETCH p.store
            WHERE p.validFrom <= :date AND p.validTo >= :date
             AND (:storeId IS NULL OR p.store.id = :storeId)
            ORDER BY p.store.name, p.product.name
            """)
    List<Promotion> findValidOn(LocalDate date, Long storeId);

}

package cz.chladil.flyerwise.product;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    @Test
    void unitPriceForSmallPackageIsPricePerKilogram() {
        Product butter = new Product("Máslo 82%", "Madeta", "Mléčné výrobky", Unit.KG, new BigDecimal("0.25"));

        BigDecimal unitPrice = butter.unitPriceFor(new BigDecimal("49.90"));

        assertEquals(new BigDecimal("199.60"), unitPrice);
    }

    @Test
    void unitPriceForPiecesIsPricePerPiece() {
        Product eggs = new Product("Vejce M", null, "Vejce", Unit.PCS, new BigDecimal("10"));

        BigDecimal unitPrice = eggs.unitPriceFor(new BigDecimal("49.90"));

        assertEquals(new BigDecimal("4.99"), unitPrice);
    }

    @Test
    void unitPriceIsRoundedToTwoDecimals() {
        Product product = new Product("Test", null, null, Unit.KG, new BigDecimal("3"));

        BigDecimal unitPrice = product.unitPriceFor(new BigDecimal("10.00"));

        assertEquals(new BigDecimal("3.33"), unitPrice);
    }

}
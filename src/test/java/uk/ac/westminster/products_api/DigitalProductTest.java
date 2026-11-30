package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DigitalProductTest {

    private DigitalProduct createEbook() {
        return new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);
    }

    @Test
    void shouldUpdatePriceWhenValid() {
        DigitalProduct ebook = createEbook();

        ebook.setPrice(7.49);

        assertEquals(7.49, ebook.getPrice(), 0.001);
    }

    @Test
    void shouldRejectNegativePrice() {
        DigitalProduct ebook = createEbook();

        assertThrows(IllegalArgumentException.class,
                () -> ebook.setPrice(-0.01));
    }

    @Test
    void shouldApplyOrdinaryDiscount() {
        DigitalProduct ebook = createEbook();

        ebook.applyDiscount(0.10);

        assertEquals(8.991, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldKeepPriceAtZeroPercentDiscount() {
        DigitalProduct ebook = createEbook();

        ebook.applyDiscount(0);

        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldApplyMaximumDiscount() {
        DigitalProduct ebook = createEbook();

        ebook.applyDiscount(0.20);

        assertEquals(7.992, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldRejectNegativeDiscount() {
        DigitalProduct ebook = createEbook();

        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(-0.01));
    }

    @Test
    void shouldRejectDiscountAboveMaximum() {
        DigitalProduct ebook = createEbook();

        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(0.21));
    }

    @Test
    void shouldKeepDiscountedPriceAfterRejectedDiscount() {
        DigitalProduct ebook = createEbook();

        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(0.21));

        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }
}

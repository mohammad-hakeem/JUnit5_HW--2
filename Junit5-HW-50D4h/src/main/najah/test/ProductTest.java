package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import main.najah.code.Product;

@DisplayName("Product Tests")
public class ProductTest {

    @Test
    @DisplayName("Create product with valid name and price")
    void testCreateProductValid() {
        Product p = new Product("Laptop", 1000);
        assertEquals("Laptop", p.getName());
        assertEquals(1000, p.getPrice());
    }

    @Test
    @DisplayName("Throw exception when creating product with negative price")
    void testCreateProductNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> new Product("Phone", -50));
    }

    @Test
    @DisplayName("Apply valid discount successfully")
    void testApplyValidDiscount() {
        Product p = new Product("Book", 200);
        p.applyDiscount(25);
        assertEquals(25, p.getDiscount());
        assertEquals(150, p.getFinalPrice());
    }

    @Test
    @DisplayName("Throw exception for negative discount")
    void testApplyNegativeDiscount() {
        Product p = new Product("Book", 200);
        assertThrows(IllegalArgumentException.class, () -> p.applyDiscount(-10));
    }

    @Test
    @DisplayName("Throw exception for discount above fifty")
    void testApplyDiscountAboveFifty() {
        Product p = new Product("Book", 200);
        assertThrows(IllegalArgumentException.class, () -> p.applyDiscount(60));
    }

    @ParameterizedTest
    @CsvSource({
        "200, 10, 180",
        "300, 20, 240",
        "100, 50, 50"
    })
    @DisplayName("Calculate final price with different discounts")
    void testGetFinalPriceParameterized(double price, double discount, double expected) {
        Product p = new Product("Item", price);
        p.applyDiscount(discount);
        assertEquals(expected, p.getFinalPrice());
    }

    @Test
    @Timeout(1)
    @DisplayName("Final price calculation should finish within one second")
    void testFinalPriceTimeout() {
        Product p = new Product("Pen", 20);
        p.applyDiscount(10);
        assertEquals(18, p.getFinalPrice());
    }
}
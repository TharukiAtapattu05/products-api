package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PhysicalProductTest {

    @Test
    void shouldApplyDiscountBelowTwentyPercent() {

        // Arrange
        PhysicalProduct product = new PhysicalProduct(
                1L, "Mushroom Growing Kit", 100.0, 2.5, "30x20x15"
        );

        // Act
        product.applyDiscount(0.10);

        // Assert
        assertEquals(90.0, product.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldCapDiscountAtTwentyPercent() {

        // Arrange
        PhysicalProduct product = new PhysicalProduct(
                1L, "Mushroom Growing Kit", 100.0, 2.5, "30x20x15"
        );

        // Act
        product.applyDiscount(0.50);

        // Assert
        assertEquals(80.0, product.getDiscountedPrice(), 0.001);
    }
}

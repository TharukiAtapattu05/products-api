package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DigitalProductTest {
    @Test
    void shouldUpdatePriceWhenValid(){
        //Arrange
        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 4.2);
        //Act
        ebook.setPrice(7.49);

        //Assert
        assertEquals(7.49, ebook.getPrice(), 0.001);
    }

    @Test
    void shouldRejectNegativePrice(){

        //Arrange
        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 4.2);

        //Act and asserts
        assertThrows(IllegalArgumentException.class, () -> ebook.setPrice(-0.01));
    }
}

package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void shouldReturnAllProducts(){
        //Arrange
        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 4.2);

        List<Product> products = List.of(ebook);

        when(productRepository.findAll()).thenReturn(products);

        // Act
        List<Product> result = productService.getAllProducts();

        // Assert
        assertEquals(1, result.size());
        assertEquals("E-book", result.get(0).getName());
    }

    @Test
    void shouldReturnProductById() {
        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 4.2);

        when(productRepository.findById(1L)).thenReturn(ebook);

        Product result = productService.getById(1L);

        assertNotNull(result);
        assertEquals("E-book", result.getName());
    }

    @Test
    void shouldReturnNullWhenProductNotFound() {
        when(productRepository.findById(99L)).thenReturn(null);

        Product result = productService.getById(99L);

        assertNull(result);
    }

    @Test
    void shouldCallRepositoryToGetAllProducts(){
        //Act
        productService.getAllProducts();

        //Assert
        verify(productRepository).findAll();

        verify(productRepository, never()).save(any());
    }
}

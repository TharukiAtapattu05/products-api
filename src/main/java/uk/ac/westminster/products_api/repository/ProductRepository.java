package uk.ac.westminster.products_api.repository;

import uk.ac.westminster.products_api.Product;
import java.util.List;

public interface ProductRepository {

    List<Product> findAll();

    Product findById(Long id);

    Product save(Product product);

    boolean deleteById(Long id);

    List<Product> findByName(String name);
}

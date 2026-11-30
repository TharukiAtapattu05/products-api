package uk.ac.westminster.products_api.repository;

import uk.ac.westminster.products_api.Product;
import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.PhysicalProduct;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InMemoryProductRepository implements ProductRepository{
    private final List<Product> products = new ArrayList<>();
    private Long nextId = 1L;

    public InMemoryProductRepository(){
        products.add(new DigitalProduct(
                nextId++, "Clean Code (E-book)", 29.99,
                "/downloads/clean-code.pdf", 4.2));

        products.add(new PhysicalProduct(
                nextId++, "27-inch Monitor", 249.99,
                5.4, "61cm * 41cm * 18cm"));
    }

    @Override
    public List<Product> findAll(){
        return products;
    }

    @Override
    public Product findById(Long id){
        for(Product product : products){
            if(product.getId().equals(id)){
                return product;
            }
        }
        return null;
    }

    @Override
    public Product save(Product product){
        product.setId(nextId++);
        products.add(product);
        return product;
    }

    @Override
    public boolean deleteById(Long id){
        return products.removeIf(product -> product.getId().equals(id));
    }

    @Override
    public List<Product> findByName(String name){
        return products.stream()
                .filter(product -> product.getName().equalsIgnoreCase(name))
                .toList();
    }
}

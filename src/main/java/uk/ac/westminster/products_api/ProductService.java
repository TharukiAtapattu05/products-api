package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.repository.ProductRepository;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    //Constructor Injection
    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    public Product getById(Long id){
        return productRepository.findById(id);
    }

    public boolean deleteById(Long id){
        return productRepository.deleteById(id);
    }

    public List<Product> findByName(String name){
        return productRepository.findByName(name);
    }

    public List<String> getAllSummaries(){

        List<String> summaries = new ArrayList<>();

        for(Product p : productRepository.findAll()){
            summaries.add(p.getSummary());
        }
        return summaries;
    }

}

package uk.ac.westminster.products_api;

import uk.ac.westminster.products_api.repository.ProductRepository;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public List<String> getAllSummaries() {
        List<String> summaries = new ArrayList<>();
        for (Product p : repository.findAll()) {
            summaries.add(p.getSummary());
        }
        return summaries;
    }

    public Product addProduct(Product product) {
        return repository.save(product);
    }

    public Product getProductById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public void deleteProduct(Long id) {
        getProductById(id);
        repository.delete(id);
    }

    // Go through the list, keep the ones whose name contains the text, collect them
    public List<Product> findByName(String name) {
        return repository.findAll().stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }
}

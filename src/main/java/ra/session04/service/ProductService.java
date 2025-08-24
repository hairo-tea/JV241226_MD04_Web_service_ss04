package ra.session04.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.session04.model.dto.ProductDTO;
import ra.session04.model.entity.Category;
import ra.session04.model.entity.Product;
import ra.session04.repository.CategoryRepository;
import ra.session04.repository.ProductRepository;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    public List<Product> findAll() {
        return productRepository.findAll();
    }
    public Product findById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found")) ;
    }
    public Product save(ProductDTO productDTO) {
       Category category = categoryRepository.findById(productDTO.getCategoryId()).orElse(null);
       Product product = new Product();
       product.setProductName(productDTO.getProductName());
       product.setPrice(productDTO.getPrice());
       product.setCategory(category);
       product.setStock(productDTO.getStock());
       return productRepository.save(product);

    }
    public Product update(ProductDTO productDTO, Long id) {
        Product old = findById(id);
        Category category = categoryRepository.findById(productDTO.getCategoryId()).orElse(null);
        old.setProductName(productDTO.getProductName());
        old.setPrice(productDTO.getPrice());
        old.setCategory(category);
        old.setStock(productDTO.getStock());
        return productRepository.save(old);
    }
    public String delete(Long id) {
        Product product = findById(id);
       if (product!=null){
           productRepository.delete(product);
           return "Product deleted";
       }
       return "Product not found";

    }
}

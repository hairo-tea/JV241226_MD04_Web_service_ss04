package ra.session04.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.session04.model.dto.ProductCartDTO;
import ra.session04.model.entity.Product;
import ra.session04.model.entity.ProductCart;
import ra.session04.repository.ProductCartRepository;
import ra.session04.repository.ProductRepository;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ProductCartService {
    @Autowired
    private ProductCartRepository productCartRepository;

    @Autowired
    private ProductRepository productRepository;

    public List<ProductCart> getProductCarts() {
        return productCartRepository.findAll();
    }

    public ProductCart getProductCartById(long id) {
        return productCartRepository.findById(id).orElseThrow(() -> new RuntimeException("Product cart not found"));
    }

    public ProductCart addProductCart(ProductCartDTO productCartDTO) {
        System.out.println("Received productId: " + productCartDTO.getProductId());
        System.out.println("Received quantity: " + productCartDTO.getQuantity());
        Product product = productRepository.findById(productCartDTO.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + productCartDTO.getProductId()));

        ProductCart newProductCart = new ProductCart();
        newProductCart.setProduct(product);
        newProductCart.setQuantity(productCartDTO.getQuantity());

        return productCartRepository.save(newProductCart);
    }
    public ProductCart updateProductCart(ProductCartDTO productCartDTO, long id) {
        Product product = productRepository.findById(productCartDTO.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + productCartDTO.getProductId()));

        ProductCart cartUpdate = productCartRepository.findById(id).orElse(null);
        cartUpdate.setProduct(product);
        cartUpdate.setQuantity(productCartDTO.getQuantity());
        return productCartRepository.save(cartUpdate);
    }
    public String deleteProductCart(long id) {
        ProductCart productCart = productCartRepository.findById(id).orElse(null);
        productCartRepository.delete(productCart);
        return "Product cart successfully deleted";
    }
}

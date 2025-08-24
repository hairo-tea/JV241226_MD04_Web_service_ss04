package ra.session04.controller;

import jakarta.persistence.GeneratedValue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.session04.model.dto.ProductCartDTO;
import ra.session04.model.entity.ProductCart;
import ra.session04.service.ProductCartService;

import java.util.List;

@RestController
@RequestMapping("/carts")
public class ProductCartController {
    @Autowired
    private ProductCartService productCartService;

    @GetMapping
    public ResponseEntity<List<ProductCart>> getAllProductCarts() {
        return new ResponseEntity<>(productCartService.getProductCarts(), HttpStatus.OK);
    }
    @PostMapping
    public ResponseEntity<ProductCart> createProductCart(@RequestBody ProductCartDTO productCartDTO) {
        return new ResponseEntity<>(productCartService.addProductCart(productCartDTO), HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<ProductCart> updateProductCart(@PathVariable long id, @RequestBody ProductCartDTO productCartDTO) {
        ProductCart productCartUpdate = productCartService.updateProductCart(productCartDTO, id);
        return new ResponseEntity<>(productCartUpdate, HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ProductCart> deleteProductCart(@PathVariable long id) {
        productCartService.deleteProductCart(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}

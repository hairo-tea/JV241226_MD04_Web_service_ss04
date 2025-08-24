package ra.session04.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.session04.model.dto.ProductList;
import ra.session04.model.entity.ProductForEx1;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductControllerForEx1 {
    List<ProductForEx1> products = Arrays.asList(
            new ProductForEx1((long) 1, "Product 1", 10000),
            new ProductForEx1((long) 2, "Product 2", 15000),
            new ProductForEx1((long) 3, "Product 3", 20000)
    );

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE, value = "/json")
    public List<ProductForEx1> getProduct() {
        return products;
    }
    @GetMapping(produces = MediaType.APPLICATION_XML_VALUE, value = "/xml")
    public ProductList getProductList() {
        return new ProductList(products);
    }
}

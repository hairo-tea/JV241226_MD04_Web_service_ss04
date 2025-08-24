package ra.session04.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.session04.model.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}

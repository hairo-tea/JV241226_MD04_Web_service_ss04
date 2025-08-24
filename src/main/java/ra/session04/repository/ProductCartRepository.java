package ra.session04.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.session04.model.entity.ProductCart;

import java.util.List;

public interface ProductCartRepository extends JpaRepository<ProductCart, Long> {
    // Lấy tất cả ProductCart theo danh sách ID
    List<ProductCart> findByIdIn(List<Long> ids);
}

package ra.session04.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.session04.model.entity.OrderDetail;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, Long> {
}

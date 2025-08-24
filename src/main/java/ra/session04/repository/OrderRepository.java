package ra.session04.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.session04.model.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}

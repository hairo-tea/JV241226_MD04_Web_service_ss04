package ra.session04.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import ra.session04.model.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}

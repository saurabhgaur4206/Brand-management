package mangement.brandmangement.repository;

import mangement.brandmangement.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByBrandId(Long brandId);
}

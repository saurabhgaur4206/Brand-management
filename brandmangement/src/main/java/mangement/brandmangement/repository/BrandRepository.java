package mangement.brandmangement.repository;



import mangement.brandmangement.entity.Brand;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BrandRepository extends JpaRepository<Brand, Long> {
    List<Brand> findByApproved(boolean approved);
}


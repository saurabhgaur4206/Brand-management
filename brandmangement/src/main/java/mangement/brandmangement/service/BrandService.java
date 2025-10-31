package mangement.brandmangement.service;

import mangement.brandmangement.entity.Brand;
import mangement.brandmangement.entity.BrandImage;
import mangement.brandmangement.entity.Review;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public interface BrandService {
    Brand createBrand(Brand brand);
    List<Brand> getAllBrands();
    Brand getBrandById(Long id);
    Brand updateBrand(Long id, Brand updatedBrand);
    void deleteBrand(Long id);
    Brand approveBrand(Long id, boolean approved);
    BrandImage uploadImage(Long brandId, MultipartFile file);
    Review addReview(Long brandId, Review review);
}


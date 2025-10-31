package mangement.brandmangement.service.Impl;
import mangement.brandmangement.entity.Brand;
import mangement.brandmangement.entity.BrandImage;
import mangement.brandmangement.entity.Review;
import mangement.brandmangement.repository.BrandImageRepository;
import mangement.brandmangement.repository.BrandRepository;
import mangement.brandmangement.repository.ReviewRepository;
import mangement.brandmangement.service.BrandService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.*;
import java.nio.file.*;
import java.util.*;

@Service
public class BrandServiceImpl implements BrandService {

    private final BrandRepository brandRepo;
    private final BrandImageRepository imageRepo;
    private final ReviewRepository reviewRepo;

    @Value("${app.file.upload-dir}")
    private String uploadDir;

    public BrandServiceImpl(BrandRepository brandRepo, BrandImageRepository imageRepo, ReviewRepository reviewRepo) {
        this.brandRepo = brandRepo;
        this.imageRepo = imageRepo;
        this.reviewRepo = reviewRepo;
    }

    @Override
    public Brand createBrand(Brand brand) {
        return brandRepo.save(brand);
    }

    @Override
    public List<Brand> getAllBrands() {
        return brandRepo.findAll();
    }

    @Override
    public Brand getBrandById(Long id) {
        return brandRepo.findById(id).orElseThrow(() -> new RuntimeException("Brand not found"));
    }

    @Override
    public Brand updateBrand(Long id, Brand updated) {
        Brand existing = getBrandById(id);
        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setWebsite(updated.getWebsite());
        return brandRepo.save(existing);
    }

    @Override
    public void deleteBrand(Long id) {
        brandRepo.deleteById(id);
    }

    @Override
    public Brand approveBrand(Long id, boolean approved) {
        Brand brand = getBrandById(id);
        brand.setApproved(approved);
        return brandRepo.save(brand);
    }

    @Override
    public BrandImage uploadImage(Long brandId, MultipartFile file) {
        try {
            Path dir = Paths.get(uploadDir);
            if (!Files.exists(dir)) Files.createDirectories(dir);
            String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
            Path filepath = dir.resolve(filename);
            Files.copy(file.getInputStream(), filepath, StandardCopyOption.REPLACE_EXISTING);

            Brand brand = getBrandById(brandId);
            BrandImage image = new BrandImage();
            image.setFilename(filename);
            image.setUrl("/uploads/" + filename);
            image.setBrand(brand);
            return imageRepo.save(image);
        } catch (IOException e) {
            throw new RuntimeException("File upload failed");
        }
    }

    @Override
    public Review addReview(Long brandId, Review review) {
        Brand brand = getBrandById(brandId);
        review.setBrand(brand);
        reviewRepo.save(review);

        double avg = reviewRepo.findByBrandId(brandId).stream()
                .mapToInt(Review::getRating).average().orElse(0.0);
        brand.setAverageRating(avg);
        brandRepo.save(brand);

        return review;
    }
}

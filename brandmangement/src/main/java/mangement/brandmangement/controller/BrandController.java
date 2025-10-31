package mangement.brandmangement.controller;

import mangement.brandmangement.entity.Brand;
import mangement.brandmangement.entity.BrandImage;
import mangement.brandmangement.entity.Review;
import mangement.brandmangement.service.BrandService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@RestController
@RequestMapping("/api/brands")
public class BrandController {

    private final BrandService service;

    public BrandController(BrandService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Brand> createBrand(@RequestBody Brand brand) {
        return new ResponseEntity<>(service.createBrand(brand), HttpStatus.CREATED);
    }

    @GetMapping
    public List<Brand> getAllBrands() {
        return service.getAllBrands();
    }

    @GetMapping("/{id}")
    public Brand getBrand(@PathVariable Long id) {
        return service.getBrandById(id);
    }

    @PutMapping("/{id}")
    public Brand updateBrand(@PathVariable Long id, @RequestBody Brand brand) {
        return service.updateBrand(id, brand);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBrand(@PathVariable Long id) {
        service.deleteBrand(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/approve")
    public Brand approveBrand(@PathVariable Long id, @RequestParam boolean approved) {
        return service.approveBrand(id, approved);
    }

    @PostMapping("/{id}/images")
    public ResponseEntity<BrandImage> uploadImage(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        return new ResponseEntity<>(service.uploadImage(id, file), HttpStatus.CREATED);
    }

    @PostMapping("/{id}/reviews")
    public ResponseEntity<Review> addReview(@PathVariable Long id, @RequestBody Review review) {
        return new ResponseEntity<>(service.addReview(id, review), HttpStatus.CREATED);
    }
}

package mangement.brandmangement.entity;




import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.*;
@Getter
@Setter
@Entity
@Table(name = "brands")
public class Brand {

    @Id
    private Long id;

    @NotBlank
    private String name;

    @Column(length = 2000)
    private String description;

    private String website;
    private String logoUrl;
    private boolean approved = false;
    private Double averageRating = 0.0;

    @OneToMany(mappedBy = "brand", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BrandImage> images = new ArrayList<>();

    public Brand() {}
    // getters and setters...
}

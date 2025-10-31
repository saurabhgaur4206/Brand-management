package mangement.brandmangement.dto;

import jakarta.validation.constraints.NotBlank;



import jakarta.validation.constraints.NotBlank;

public class BrandRequestDto {
    @NotBlank
    private String name;
    private String description;
    private String website;

    // getters/setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getWebsite() { return website; }
    public void setWebsite(String website) { this.website = website; }
}

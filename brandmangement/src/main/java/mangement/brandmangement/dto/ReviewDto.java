package mangement.brandmangement.dto;


import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class ReviewDto {
    @NotBlank
    private String author;

    @Min(1) @Max(5)
    private int rating;

    private String message;

    // getters/setters
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}

import java.time.Instant;
import java.util.UUID;

public class Seller {
    private String id;
    private String name;
    private String email;
    private Double rating;
    private Instant createdAt;

    // No-arg constructor
    public Seller() {
    }

    // Full constructor
    public Seller(String id, String name, String email, Double rating, Instant createdAt) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.rating = rating;
        this.createdAt = createdAt;
    }

    // Factory method
    public static Seller create(String name, String email, Double rating) {
        return new Seller(UUID.randomUUID().toString(), name, email, rating, Instant.now());
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return String.format("Seller{id='%s', name='%s', email='%s', rating=%.1f, createdAt=%s}",
                id, name, email, rating, createdAt);
    }
}

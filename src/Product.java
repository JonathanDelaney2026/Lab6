import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class Product {
    private String id;
    private String sellerId;
    private String title;
    private String description;
    private BigDecimal price;
    private Integer quantity;
    private ProductStatus status;
    private Instant createdAt;
    private Instant updatedAt;

    public enum ProductStatus {
        ACTIVE, INACTIVE
    }

    // No-arg constructor
    public Product() {
    }

    // Full constructor
    public Product(String id, String sellerId, String title, String description,
                   BigDecimal price, Integer quantity, ProductStatus status,
                   Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.sellerId = sellerId;
        this.title = title;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Factory method
    public static Product create(String sellerId, String title, String description,
                                 BigDecimal price, Integer quantity) {
        Instant now = Instant.now();
        return new Product(UUID.randomUUID().toString(), sellerId, title, description,
                price, quantity, ProductStatus.ACTIVE, now, now);
    }

    public void update(String title, String description, BigDecimal price,
                       Integer quantity, ProductStatus status) {
        this.title = title;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
        this.status = status;
        this.updatedAt = Instant.now();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSellerId() {
        return sellerId;
    }

    public void setSellerId(String sellerId) {
        this.sellerId = sellerId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public ProductStatus getStatus() {
        return status;
    }

    public void setStatus(ProductStatus status) {
        this.status = status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return String.format("Product{id='%s', sellerId='%s', title='%s', price=$%.2f, qty=%d, status=%s}",
                id, sellerId, title, price, quantity, status);
    }
}

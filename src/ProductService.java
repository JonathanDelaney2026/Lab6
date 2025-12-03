import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class ProductService {
    private final ProductRepository productRepository;
    private final SellerRepository sellerRepository;

    public ProductService(ProductRepository productRepository, SellerRepository sellerRepository) {
        this.productRepository = productRepository;
        this.sellerRepository = sellerRepository;
    }

    public Product addProduct(String sellerId, String title, String description,
                              BigDecimal price, Integer quantity) {
        if (sellerId == null || sellerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Seller ID cannot be empty");
        }
        if (!sellerRepository.findById(sellerId).isPresent()) {
            throw new IllegalArgumentException("Seller not found: " + sellerId);
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Product title cannot be empty");
        }
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Product description cannot be empty");
        }
        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Product price must be greater than 0");
        }
        if (quantity == null || quantity < 0) {
            throw new IllegalArgumentException("Product quantity cannot be negative");
        }

        Product product = Product.create(sellerId, title, description, price, quantity);
        return productRepository.save(product);
    }

    public Optional<Product> getProduct(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Product ID cannot be empty");
        }
        return productRepository.findById(id);
    }

    public Product updateProduct(String id, String title, String description,
                                 BigDecimal price, Integer quantity, Product.ProductStatus status) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + id));

        if (title != null && !title.trim().isEmpty()) {
            product.setTitle(title);
        }
        if (description != null && !description.trim().isEmpty()) {
            product.setDescription(description);
        }
        if (price != null && price.compareTo(BigDecimal.ZERO) > 0) {
            product.setPrice(price);
        }
        if (quantity != null && quantity >= 0) {
            product.setQuantity(quantity);
        }
        if (status != null) {
            product.setStatus(status);
        }
        product.setUpdatedAt(java.time.Instant.now());

        return productRepository.save(product);
    }

    public List<Product> getProductsBySeller(String sellerId) {
        if (sellerId == null || sellerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Seller ID cannot be empty");
        }
        return productRepository.findBySellerId(sellerId);
    }

    public List<Product> getProductsByStatus(Product.ProductStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }
        return productRepository.findByStatus(status);
    }

    public List<Product> searchProducts(String query) {
        if (query == null || query.trim().isEmpty()) {
            throw new IllegalArgumentException("Search query cannot be empty");
        }
        return productRepository.searchByTitleOrDescription(query);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public boolean deleteProduct(String id) {
        return productRepository.delete(id);
    }
}

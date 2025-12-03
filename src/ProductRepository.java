import java.util.*;
import java.util.stream.Collectors;

public class ProductRepository {
    private final Map<String, Product> products = new HashMap<>();

    public Product save(Product product) {
        products.put(product.getId(), product);
        return product;
    }

    public Optional<Product> findById(String id) {
        return Optional.ofNullable(products.get(id));
    }

    public List<Product> findBySellerId(String sellerId) {
        return products.values().stream()
                .filter(p -> p.getSellerId().equals(sellerId))
                .collect(Collectors.toList());
    }

    public List<Product> findByStatus(Product.ProductStatus status) {
        return products.values().stream()
                .filter(p -> p.getStatus() == status)
                .collect(Collectors.toList());
    }

    public List<Product> searchByTitleOrDescription(String query) {
        String lowerQuery = query.toLowerCase();
        return products.values().stream()
                .filter(p -> p.getTitle().toLowerCase().contains(lowerQuery) ||
                            p.getDescription().toLowerCase().contains(lowerQuery))
                .collect(Collectors.toList());
    }

    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    public boolean delete(String id) {
        return products.remove(id) != null;
    }

    public int count() {
        return products.size();
    }
}

import java.util.*;

public class SellerRepository {
    private final Map<String, Seller> sellers = new HashMap<>();

    public Seller save(Seller seller) {
        sellers.put(seller.getId(), seller);
        return seller;
    }

    public Optional<Seller> findById(String id) {
        return Optional.ofNullable(sellers.get(id));
    }

    public Optional<Seller> findByEmail(String email) {
        return sellers.values().stream()
                .filter(s -> s.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    public List<Seller> findAll() {
        return new ArrayList<>(sellers.values());
    }

    public boolean delete(String id) {
        return sellers.remove(id) != null;
    }

    public int count() {
        return sellers.size();
    }
}

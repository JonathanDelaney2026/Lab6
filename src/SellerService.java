import java.util.List;
import java.util.Optional;

public class SellerService {
    private final SellerRepository sellerRepository;

    public SellerService(SellerRepository sellerRepository) {
        this.sellerRepository = sellerRepository;
    }

    public Seller addSeller(String name, String email, Double rating) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Seller name cannot be empty");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Seller email cannot be empty");
        }
        if (sellerRepository.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("Seller with email " + email + " already exists");
        }
        if (rating == null || rating < 0 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 0 and 5");
        }

        Seller seller = Seller.create(name, email, rating);
        return sellerRepository.save(seller);
    }

    public Optional<Seller> getSeller(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Seller ID cannot be empty");
        }
        return sellerRepository.findById(id);
    }

    public Seller updateSeller(String id, String name, Double rating) {
        Seller seller = sellerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Seller not found: " + id));

        if (name != null && !name.trim().isEmpty()) {
            seller.setName(name);
        }
        if (rating != null && rating >= 0 && rating <= 5) {
            seller.setRating(rating);
        }

        return sellerRepository.save(seller);
    }

    public List<Seller> getAllSellers() {
        return sellerRepository.findAll();
    }

    public boolean deleteSeller(String id) {
        return sellerRepository.delete(id);
    }
}

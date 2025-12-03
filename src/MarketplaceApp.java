import java.math.BigDecimal;
import java.util.List;

public class MarketplaceApp {

    public static void main(String[] args) {
        // Initialize repositories and services
        SellerRepository sellerRepository = new SellerRepository();
        ProductRepository productRepository = new ProductRepository();
        SellerService sellerService = new SellerService(sellerRepository);
        ProductService productService = new ProductService(productRepository, sellerRepository);

        System.out.println("\n========== ONLINE MARKETPLACE DEMO ==========\n");

        // 1. Add sellers
        System.out.println("1. ADDING SELLERS");
        System.out.println("   ---");
        Seller seller1 = sellerService.addSeller("TechHub", "techhub@example.com", 4.8);
        Seller seller2 = sellerService.addSeller("BookWorld", "bookworld@example.com", 4.5);
        System.out.println("   Added: " + seller1);
        System.out.println("   Added: " + seller2);

        // 2. Add products
        System.out.println("\n2. ADDING PRODUCTS");
        System.out.println("   ---");
        Product prod1 = productService.addProduct(
                seller1.getId(), "Laptop", "High-performance laptop with 16GB RAM",
                new BigDecimal("999.99"), 5
        );
        Product prod2 = productService.addProduct(
                seller1.getId(), "Wireless Mouse", "Ergonomic wireless mouse",
                new BigDecimal("29.99"), 50
        );
        Product prod3 = productService.addProduct(
                seller2.getId(), "Java Programming Book", "Learn Java in 30 days",
                new BigDecimal("49.99"), 20
        );
        System.out.println("   Added: " + prod1);
        System.out.println("   Added: " + prod2);
        System.out.println("   Added: " + prod3);

        // 3. View a product by ID
        System.out.println("\n3. VIEWING PRODUCT BY ID");
        System.out.println("   ID: " + prod1.getId());
        productService.getProduct(prod1.getId()).ifPresent(p ->
                System.out.println("   Found: " + p)
        );

        // 4. Update a product
        System.out.println("\n4. UPDATING PRODUCT");
        System.out.println("   ID: " + prod1.getId());
        Product updated = productService.updateProduct(
                prod1.getId(), "Laptop Pro", "High-performance laptop with 32GB RAM",
                new BigDecimal("1299.99"), 3, Product.ProductStatus.ACTIVE
        );
        System.out.println("   Updated: " + updated);

        // 5. View seller
        System.out.println("\n5. VIEWING SELLER BY ID");
        System.out.println("   ID: " + seller1.getId());
        sellerService.getSeller(seller1.getId()).ifPresent(s ->
                System.out.println("   Found: " + s)
        );

        // 6. List products by seller
        System.out.println("\n6. LISTING PRODUCTS BY SELLER");
        System.out.println("   Seller: " + seller1.getName());
        List<Product> seller1Products = productService.getProductsBySeller(seller1.getId());
        seller1Products.forEach(p -> System.out.println("      - " + p.getTitle() + " ($" + p.getPrice() + ")"));

        // 7. List all products
        System.out.println("\n7. LISTING ALL PRODUCTS");
        List<Product> allProducts = productService.getAllProducts();
        allProducts.forEach(p -> System.out.println("      - " + p.getTitle() + " (Seller ID: " + p.getSellerId() + ")"));

        // 8. Search products
        System.out.println("\n8. SEARCHING PRODUCTS");
        System.out.println("   Query: 'Java'");
        List<Product> searchResults = productService.searchProducts("Java");
        searchResults.forEach(p -> System.out.println("      - " + p.getTitle()));

        // 9. List products by status
        System.out.println("\n9. LISTING ACTIVE PRODUCTS");
        List<Product> activeProducts = productService.getProductsByStatus(Product.ProductStatus.ACTIVE);
        System.out.println("   Total active: " + activeProducts.size());
        activeProducts.forEach(p -> System.out.println("      - " + p.getTitle()));

        // 10. Update seller
        System.out.println("\n10. UPDATING SELLER");
        System.out.println("    ID: " + seller1.getId());
        Seller updatedSeller = sellerService.updateSeller(seller1.getId(), "TechHub Pro", 4.9);
        System.out.println("    Updated: " + updatedSeller);

        // 11. Deactivate a product
        System.out.println("\n11. DEACTIVATING PRODUCT");
        System.out.println("    ID: " + prod2.getId());
        Product deactivated = productService.updateProduct(
                prod2.getId(), prod2.getTitle(), prod2.getDescription(),
                prod2.getPrice(), prod2.getQuantity(), Product.ProductStatus.INACTIVE
        );
        System.out.println("    Updated: " + deactivated);

        // 12. List all sellers
        System.out.println("\n12. LISTING ALL SELLERS");
        List<Seller> allSellers = sellerService.getAllSellers();
        allSellers.forEach(s -> System.out.println("      - " + s.getName() + " (Rating: " + s.getRating() + ")"));

        System.out.println("\n==========================================\n");
    }
}

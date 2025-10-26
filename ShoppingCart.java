import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<Product> products;
    
    public ShoppingCart() {
        this.products = new ArrayList<>();
    }
    
    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Dodano do koszyka: " + product.getName());
    }
    
    public void displayCart() {
        System.out.println("\n==============================");
        System.out.println("      ZAWARTOŚĆ KOSZYKA      ");
        System.out.println("==============================\n");
        
        if (products.isEmpty()) {
            System.out.println("Koszyk jest pusty!");
            return;
        }
        
        for (Product product : products) {
            product.displayInfo();
        }
        
        System.out.println("==============================");
        System.out.println("SUMA DO ZAPŁATY: " + String.format("%.2f", calculateTotal()) + " zł");
        System.out.println("==============================\n");
    }
    
    public double calculateTotal() {
        double total = 0;
        for (Product product : products) {
            if (product instanceof Discountable) {
                total += ((Discountable) product).getDiscountedPrice();
            } else {
                total += product.getPrice();
            }
        }
        return total;
    }
    
    public List<Product> getProducts() {
        return products;
    }
}
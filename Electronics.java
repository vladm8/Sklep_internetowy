public class Electronics extends Product implements Discountable {
    private String brand;
    private int warrantyMonths;
    private double discount;
    
    public Electronics(String name, double price, String id, String brand, int warrantyMonths) {
        super(name, price, id);
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
        this.discount = 0;
    }
    
    public String getBrand() {
        return brand;
    }
    
    public int getWarrantyMonths() {
        return warrantyMonths;
    }
    
    @Override
    public void applyDiscount(double percentage) {
        this.discount = percentage;
    }
    
    @Override
    public double getDiscountedPrice() {
        return price - (price * discount / 100);
    }
    
    @Override
    public void displayInfo() {
        System.out.println("=== ELEKTRONIKA ===");
        super.displayInfo();
        System.out.println("Marka: " + brand);
        System.out.println("Gwarancja: " + warrantyMonths + " miesięcy");
        if (discount > 0) {
            System.out.println("Zniżka: " + discount + "%");
            System.out.println("Cena po zniżce: " + String.format("%.2f", getDiscountedPrice()) + " zł");
        }
        System.out.println();
    }
}
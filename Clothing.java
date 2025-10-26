public class Clothing extends Product implements Discountable {
    private String size;
    private String material;
    private double discount;
    
    public Clothing(String name, double price, String id, String size, String material) {
        super(name, price, id);
        this.size = size;
        this.material = material;
        this.discount = 0;
    }
    
    public String getSize() {
        return size;
    }
    
    public String getMaterial() {
        return material;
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
        System.out.println("=== ODZIEŻ ===");
        super.displayInfo();
        System.out.println("Rozmiar: " + size);
        System.out.println("Materiał: " + material);
        if (discount > 0) {
            System.out.println("Zniżka: " + discount + "%");
            System.out.println("Cena po zniżce: " + String.format("%.2f", getDiscountedPrice()) + " zł");
        }
        System.out.println();
    }
}
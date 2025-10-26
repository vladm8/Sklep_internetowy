public class Product {
    protected String name;
    protected double price;
    protected String id;
    
    public Product(String name, double price, String id) {
        this.name = name;
        this.price = price;
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public double getPrice() {
        return price;
    }
    
    public String getId() {
        return id;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Nazwa: " + name);
        System.out.println("Cena: " + String.format("%.2f", price) + " zł");
    }
}
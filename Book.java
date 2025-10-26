public class Book extends Product implements Discountable {
    private String author;
    private int pages;
    private double discount;
    
    public Book(String name, double price, String id, String author, int pages) {
        super(name, price, id);
        this.author = author;
        this.pages = pages;
        this.discount = 0;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public int getPages() {
        return pages;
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
        System.out.println("=== KSIĄŻKA ===");
        super.displayInfo();
        System.out.println("Autor: " + author);
        System.out.println("Liczba stron: " + pages);
        if (discount > 0) {
            System.out.println("Zniżka: " + discount + "%");
            System.out.println("Cena po zniżce: " + String.format("%.2f", getDiscountedPrice()) + " zł");
        }
        System.out.println();
    }
}
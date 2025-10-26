public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   WITAMY W SKLEPIE INTERNETOWYM!");
        System.out.println("========================================\n");

        Book book1 = new Book("W pustyni i w puszczy", 29.99, "B1", "Henryk Sienkiewicz", 320);
        Book book2 = new Book("Władca Pierścieni", 49.99, "B2", "J.R.R. Tolkien", 1178);
        
        Electronics laptop = new Electronics("Laptop MacBook Air M4", 4599.00, "E1", "Dell", 24);
        Electronics phone = new Electronics("Smartfon Samsung Galaxy S22", 2499.00, "E2", "Samsung", 12);
        
        Clothing tshirt = new Clothing("T-shirt bawełniany", 39.99, "C1", "M", "Bawełna");
        Clothing jeans = new Clothing("Spodnie jeansowe", 149.99, "C2", "L", "Denim");

        System.out.println("Stosowanie zniżek...\n");
        book1.applyDiscount(15);
        laptop.applyDiscount(10);
        tshirt.applyDiscount(20);

        ShoppingCart cart = new ShoppingCart();

        System.out.println("\nDodawanie produktów do koszyka:\n");
        cart.addProduct(book1);
        cart.addProduct(book2);
        cart.addProduct(laptop);
        cart.addProduct(phone);
        cart.addProduct(tshirt);
        cart.addProduct(jeans);

        cart.displayCart();

        System.out.println("Dziękujemy za zakupy!");
        System.out.println("Liczba produktów w koszyku: " + cart.getProducts().size());
    }
}
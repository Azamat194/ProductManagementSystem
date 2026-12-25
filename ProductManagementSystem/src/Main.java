// Assignment 1 - Product Management System
public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Football");
        products[0].setCategory("Sports");
        products[0].setPrice(12500.0);

        products[1] = new Product("Kettle", "Kitchen", 16900.0);

        products[2] = new Product();
        products[2].setName("Hoodie");
        products[2].setCategory("Clothing");
        products[2].setPrice(22500.0);

        products[3] = new Product("Guitar", "Musical Instruments", 78000.0);
        products[4] = new Product("Puzzle", "Toys", 4900.0);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        System.out.println();
        for (Product product : products) {
            System.out.println(product.toString());
        }
    }
}

public class ProductDetails {
    String name;
    int price;

    ProductDetails(String n, int p) {
        name = n;
        price = p;
    }

    void display() {
        System.out.println("Product: " + name);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
        ProductDetails p1 = new ProductDetails("Laptop", 50000);
        ProductDetails p2 = new ProductDetails("Mouse", 799);
        p1.display();
        p2.display();
    }
}

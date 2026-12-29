
package classandObject;

class Product1 {

    private int productId;
    private String productName;
    private int quantity;

    public void setDetails(int id, String name, int q) {
        productId = id;
        productName = name;
        quantity = q;
    }

    public void displayDetails() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Quantity: " + quantity);
    }
}

public class ProductDetails {

    public static void main(String[] args) {

        Product1 p1 = new Product1();

        p1.setDetails(101, "Laptop", 5);

        p1.displayDetails();
    }
}

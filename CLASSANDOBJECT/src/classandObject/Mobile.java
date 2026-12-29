package classandObject;

public class Mobile {

    private String brand;
    private String model;
    private double price;

    // Setter for brand
    public void setBrand(String brand) {
        this.brand = brand;
    }

    // Getter for brand
    public String getBrand() {
        return brand;
    }

    // Setter for model
    public void setModel(String model) {
        this.model = model;
    }

    // Getter for model
    public String getModel() {
        return model;
    }

    // Setter for price
    public void setPrice(double price) {
        this.price = price;
    }

    // Getter for price
    public double getPrice() {
        return price;
    }

    public static void main(String[] args) {

        Mobile m = new Mobile();

        m.setBrand("Samsung");
        m.setModel("S25FE");
        m.setPrice(50000);

        System.out.println("Brand: " + m.getBrand());
        System.out.println("Model: " + m.getModel());
        System.out.println("Price: " + m.getPrice());
    }
}
public class Laptop {
    String model;
    double price;

    public Laptop(String model, double price) {
        this.model = model;
        this.price = price;
    }
        
    public void displayInfo() {
        System.out.println("Laptop Model: " + model);
        System.out.println("Price: $" + price);
    }
}

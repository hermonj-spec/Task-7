public class BusinessLaptop extends Laptop {
    double weight;

    public BusinessLaptop(String model, double price, double weight) {
        super(model, price);
        this.weight = weight;
    }
}

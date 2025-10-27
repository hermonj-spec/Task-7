public class GamingLaptop extends Laptop {
    String gpu;

    public GamingLaptop(String model, double price, String gpu) {
        super(model, price);
        this.gpu = gpu;
    }
}

public class Main {
    public static void main(String[] args) {
        Company company = new Company();
        company.companyInfo();

        System.out.println();

        Laptop gamingLaptop = new GamingLaptop("DELL", 1500, "RTX 4060");
        Laptop businessLaptop = new BusinessLaptop("EliteBook 850", 1300, 1.2);

        if (gamingLaptop instanceof GamingLaptop) {
            System.out.println("This is a Gaming Laptop.");
            gamingLaptop.displayInfo();
        }

        System.out.println();

        if (businessLaptop instanceof BusinessLaptop) {
            System.out.println("This is a Business Laptop.");
            businessLaptop.displayInfo();
        }

        System.out.println();

        if (gamingLaptop instanceof Laptop) {
            System.out.println("GamingLaptop is also a Laptop!");
        }

        if (businessLaptop instanceof Laptop) {
            System.out.println("BusinessLaptop is also a Laptop!");
        }
    }
}

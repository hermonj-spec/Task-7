public class Main {
    public static void main(String[] args) {
        Company company = new Company();
        company.companyInfo();

        System.out.println();

        Laptop gamingLaptop = new GamingLaptop("DELL", 1500, "RTX 4060");
        Laptop businessLaptop = new BusinessLaptop("EliteBook 850", 1300, 1.2);
    }
}

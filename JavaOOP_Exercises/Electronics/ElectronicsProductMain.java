package Electronics;

public class ElectronicsProductMain {
    public static void main(String[] args) {
        ElectronicsProduct ep = new ElectronicsProduct("E1001", "Smartphone", 799.99);
        ep.displayProductInfo();
        ep.applyDiscount(10);
        System.out.printf("Final Price: $%.2f%n%n", ep.getFinalPrice());

        WashingMachine wm = new WashingMachine("WM2001", "LG Washer", 1200.00, 24);
        wm.displayProductInfo();
        wm.applyDiscount(15);
        wm.extendWarranty(12);
        System.out.printf("Final Price: $%.2f%n", wm.getFinalPrice());
    }
}

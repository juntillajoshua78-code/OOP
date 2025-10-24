package Building;

public class BuildingMain {
    public static void main(String[] args) {
        ResidentialBuilding residentialBuilding = new ResidentialBuilding(
                "123 Maple Street", 5, 1500.0, 20, 1200.0);
        residentialBuilding.displayDetails();

        System.out.println();

        CommercialBuilding commercialBuilding = new CommercialBuilding(
                "456 Oak Avenue", 10, 5000.0, 3000.0, 25.0);
        commercialBuilding.displayDetails();
    }
}

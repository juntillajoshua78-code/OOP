package CustomerOrder;

import java.time.LocalDate;

public class CustomerOrderMain {
    public static void main(String[] args) {
        OnlineOrder order = new OnlineOrder(
            "ORD12345",
            "John Doe",
            LocalDate.of(2025, 10, 23),
            "Metro Manila",
            "TRK987654321"
        );

        System.out.println("== Online Order Details ==");
        order.displayOnlineOrderDetails();

        System.out.println("\nUpdating tracking status...\n");
        order.updateTrackingStatus("Shipped");

        order.displayOnlineOrderDetails();
    }
}

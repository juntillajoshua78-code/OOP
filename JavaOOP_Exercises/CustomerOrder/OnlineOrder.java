package CustomerOrder;

public class OnlineOrder extends CustomerOrder {
    private String deliveryAddress;
    private String trackingNumber;
    private String trackingStatus;

    public OnlineOrder(String orderId, String customer, LocalDate orderDate,
                       String deliveryAddress, String trackingNumber) {
        super(orderId, customer, orderDate);
        this.deliveryAddress = deliveryAddress;
        this.trackingNumber = trackingNumber;
        this.trackingStatus = "Pending";
    }

    // Estimate delivery time based on city or region
    public int estimateDeliveryDays() {
        if (deliveryAddress.toLowerCase().contains("metro")) {
            return 2;
        } else if (deliveryAddress.toLowerCase().contains("city")) {
            return 3;
        } else {
            return 5; // remote areas
        }
    }

    // Update tracking status
    public void updateTrackingStatus(String status) {
        this.trackingStatus = status;
    }

    public void displayOnlineOrderDetails() {
        super.displayOrderDetails();
        System.out.println("Delivery Address: " + deliveryAddress);
        System.out.println("Tracking Number: " + trackingNumber);
        System.out.println("Tracking Status: " + trackingStatus);
        System.out.println("Estimated Delivery Time: " + estimateDeliveryDays() + " days");
    }
}

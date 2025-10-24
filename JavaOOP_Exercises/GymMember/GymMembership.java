package GymMember;

public class GymMembership {
    protected String memberName;
    protected String membershipType; // e.g., "Basic", "Standard"
    protected int durationMonths;    // Membership duration in months

    public GymMembership(String memberName, String membershipType, int durationMonths) {
        this.memberName = memberName;
        this.membershipType = membershipType;
        this.durationMonths = durationMonths;
    }

    public double calculateFee() {
        double monthlyRate;

        switch (membershipType.toLowerCase()) {
            case "basic":
                monthlyRate = 500;
                break;
            case "standard":
                monthlyRate = 800;
                break;
            default:
                monthlyRate = 600; // default rate
        }

        return monthlyRate * durationMonths;
    }

    public void checkSpecialOffer() {
        if (durationMonths >= 12) {
            System.out.println(" Special Offer: 1 month free!");
        } else {
            System.out.println("No special offers at this time.");
        }
    }

    public void displayMembershipDetails() {
        System.out.println("Member Name: " + memberName);
        System.out.println("Membership Type: " + membershipType);
        System.out.println("Duration: " + durationMonths + " months");
        System.out.println("Total Fee: ₱" + calculateFee());
    }
}

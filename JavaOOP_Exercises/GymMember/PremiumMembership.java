package GymMember;

public class PremiumMembership extends GymMembership {
    private boolean personalTrainer;
    private boolean spaAccess;

    public PremiumMembership(String memberName, int durationMonths, boolean personalTrainer, boolean spaAccess) {
        super(memberName, "Premium", durationMonths);
        this.personalTrainer = personalTrainer;
        this.spaAccess = spaAccess;
    }

    @Override
    public double calculateFee() {
        double baseRate = 1200; // base rate for premium
        double fee = baseRate * durationMonths;

        if (personalTrainer) {
            fee += 300 * durationMonths;
        }

        if (spaAccess) {
            fee += 200 * durationMonths;
        }

        return fee;
    }

    @Override
    public void checkSpecialOffer() {
        if (durationMonths >= 6) {
            System.out.println("🎉 Premium Special: Free gym bag & access to VIP lounge!");
        } else {
            System.out.println("No special offers for premium membership.");
        }
    }

    @Override
    public void displayMembershipDetails() {
        System.out.println("Member Name: " + memberName);
        System.out.println("Membership Type: Premium");
        System.out.println("Duration: " + durationMonths + " months");
        System.out.println("Includes Personal Trainer: " + (personalTrainer ? "Yes" : "No"));
        System.out.println("Includes Spa Access: " + (spaAccess ? "Yes" : "No"));
        System.out.println("Total Fee: ₱" + calculateFee());
    }
}

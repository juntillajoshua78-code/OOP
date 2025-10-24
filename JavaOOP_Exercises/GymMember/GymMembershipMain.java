package GymMember;

public class GymMembershipMain {
    public static void main(String[] args) {
        GymMembership basicMember = new GymMembership("Alice", "Basic", 12);
        PremiumMembership premiumMember = new PremiumMembership("Bob", 6, true, true);

        System.out.println("== Basic Membership ==");
        basicMember.displayMembershipDetails();
        basicMember.checkSpecialOffer();

        System.out.println("\n== Premium Membership ==");
        premiumMember.displayMembershipDetails();
        premiumMember.checkSpecialOffer();
    }
}

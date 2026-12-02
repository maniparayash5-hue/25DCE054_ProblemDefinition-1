package club.app;
import club.model.*;

public class Main{

    public static void main(String[] args){

        Membership[] members = new Membership[4];

        members[0] = new BasicMembership("Asha", 3);
        System.out.println("Created: " + members[0].receipt());

        members[1] = new BasicMembership("Ravi");
        System.out.println("Created: " + members[1].receipt());

        members[2] = new PremiumMembership("Meera", 6);
        System.out.println("Created: " + members[2].receipt());

        members[3] = new PremiumMembership("Karan", 12);
        System.out.println("Created: " + members[3].receipt());

        try {
            BasicMembership b = new BasicMembership("Tina", 0);
        }
        catch (InvalidDurationException e){
            System.out.println("Rejected: " + e.getMessage());
        }

        freezeMember(members[2], 20);
        freezeMember(members[2], 15);
        freezeMember(members[3], 30);
        freezeMember(members[0], 10);
        double total = 0;

        for(int i = 0; i < members.length; i++){
            total = total + members[i].totalFee();
        }

        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.println("Total fees: Rs. " + String.format("%.2f", total));
    }

    public static void freezeMember(Membership member, int days){

        if(member instanceof Freezable){

            Freezable f = (Freezable) member;

            try{
                f.freeze(days);

                System.out.println(member.getName()
                        + ": frozen " + days + " day(s)");
            }
            catch (FreezeLimitException e) {

                System.out.println(member.getName()
                        + ": " + e.getMessage());
            }
        }
        else{
            System.out.println(member.getName()
                    + ": freezing not available for " + member.type());
        }
    }
}
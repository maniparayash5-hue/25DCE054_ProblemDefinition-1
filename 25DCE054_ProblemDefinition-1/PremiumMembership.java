public class PremiumMembership extends Membership implements Freezable{

    private int frozenDays = 0;

    public PremiumMembership(String name, int months){
        super(name, months);
    }
    public PremiumMembership(String name){
        this(name, 1);
    }
    public String type(){
        return "PREMIUM";
    }
    protected double monthlyFee(){
        return 2500;
    }
    public double totalFee(){
        double total = super.totalFee();
        if(months >= 6) {
            total = total - (total * 10 / 100);}
        return total;
    }

    public void freeze(int days) throws FreezeLimitException{
        if(frozenDays + days > MAX_FREEZE_DAYS){
            throw new FreezeLimitException(
                "Freeze limit exceeded: only "
                + (MAX_FREEZE_DAYS - frozenDays) + " day(s) left");
        }
        frozenDays = frozenDays + days;
    }
    public int getFrozenDays(){
        return frozenDays;
    }
}
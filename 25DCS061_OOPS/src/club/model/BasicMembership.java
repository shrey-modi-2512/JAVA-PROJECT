package club.model;

public class BasicMembership extends Membership {

    
    public BasicMembership(String name, int months) {
        super(name, months);
    }

    public BasicMembership(String name) {
        super(name);
    }



    @Override
    public String type() {
        return "BASIC";
    }

    @Override
    protected double monthlyFee() {
        return 1000;
    }


}

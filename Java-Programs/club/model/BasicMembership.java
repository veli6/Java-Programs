package club.model;
public class BasicMembership extends Membership {
    public BasicMembership(String name) {
        super(name);
    }
    public BasicMembership(String name, int months) {
        super(name, months);
    }
    public String type() {
        return "BASIC";
    }
    protected double monthlyFee() {
        return 1000;
    }
}


public class Zork extends Alien {
    private int legs;
    private int arms;

    public Zork(String name, int legs, int arms) {
        super(name);
        this.legs = legs;
        this.arms = arms;
    }

    public int getLegs() {
        return legs;
    }

    public void setLegs(int legs) {
        this.legs = legs;
    }

    public int getArms() {
        return arms;
    }

    public void setArms(int arms) {
        this.arms = arms;
    }

    @Override

    public String toString() {
        return super.toString() + "Number of arms: " + getArms() + ", number of legs " + getLegs();
    }
}

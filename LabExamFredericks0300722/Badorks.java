public class Badorks extends Zork {
    private int fingers;

    public Badorks(String name, int legs, int arms, int fingers) {
        super(name, legs, arms);
        this.fingers = fingers;
    }

    public int getFingers() {
        return fingers;
    }

    public void setFingers(int fingers) {
        this.fingers = fingers;
    }

    @Override
    public String toString() {
        return super.toString() + ", numFingers: " + getFingers();
    }
}

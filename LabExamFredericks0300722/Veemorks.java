public class Veemorks extends Alien {
    private int tentacles;

    public Veemorks(String name, int tentacles) {
        super(name);
        this.tentacles = tentacles;
    }

    public int getTentacles() {
        return tentacles;
    }

    public void setTentacles(int tentacles) {
        this.tentacles = tentacles;
    }

    @Override
    public String toString() {
        return "Number of tentacles: " + getTentacles();
    }
}

public class Bleemorks extends Veemorks {
    private int spikes;

    public Bleemorks(String name, int tentacles, int spikes) {
        super(name, tentacles);
        this.spikes = spikes;
    }

    public int getSpikes() {
        return spikes;
    }

    public void setSpikes(int spikes) {
        this.spikes = spikes;
    }

    @Override
    public String toString() {
        return super.toString() + ", numSpikes: " + getSpikes();
    }
}

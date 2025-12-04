public class Quadorks extends Zork {
    private int toes;

    public Quadorks(String name, int legs, int arms, int toes) {
        super(name, legs, arms);
        this.toes = toes;
    }

    public int getToes() {
        return toes;
    }

    public void setToes(int toes) {
        this.toes = toes;
    }

    @Override
    public String toString() {
        return super.toString() + ", numToes: " + getToes();
    }
}

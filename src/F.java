public class F extends E {
    int v;

    public F(int r, int v) {
        super(r);
        this.v = v;
    }

    public int getV() {
        return v;
    }

    public void setV(int v) {
        this.v = v;
    }

    @Override
    public String toString() {
        return super.toString() + ", v: " + v;
    }
}

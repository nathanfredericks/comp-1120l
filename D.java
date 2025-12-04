public class D extends A {
    int q;

    public D(int x, int y, int q) {
        super(x, y);
        this.q = q;
    }

    public int getQ() {
        return q;
    }

    public void setQ(int q) {
        this.q = q;
    }

    @Override
    public String toString() {
        return super.toString() + ", q: " + q;
    }
}

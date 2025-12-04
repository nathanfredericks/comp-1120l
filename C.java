public class C extends B {
    int w;

    public C(int x, int y, int z, int w) {
        super(x, y, z);
        this.w = w;
    }

    public int getW() {
        return w;
    }

    public void setW(int w) {
        this.w = w;
    }

    @Override
    public String toString() {
        return super.toString() + ", w: " + w;
    }
}

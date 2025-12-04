public class Point extends Geometry {
    private int x = 0;
    private int y = 0;

    public Point(int x, int y) {
        super();
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Point getBarycentre(){
        return this;
    }

    public void draw(SimpleDrawer simpleDrawer) {
        simpleDrawer.drawPoint(x, y);
    }

    @Override
    public String toString() {
        return super.getNom() + "("+ x + ", " + y + ")";
    }

}

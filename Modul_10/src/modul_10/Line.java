package modul_10;

public class Line implements Relation {
    double x1, x2, y1, y2;

    public Line() {
    }

    public Line(double x1, double y1, double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    public double getLength() {
        return Math.sqrt((x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1));
    }

    @Override
    public boolean isGreater(Object a, Object b) {
        return ((Line) a).getLength() > ((Line) b).getLength();
    }

    @Override
    public boolean isLess(Object a, Object b) {
        return ((Line) a).getLength() < ((Line) b).getLength();
    }

    @Override
    public boolean isEqual(Object a, Object b) {
        return ((Line) a).getLength() == ((Line) b).getLength();
    }
}
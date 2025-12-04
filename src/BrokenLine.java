import java.awt.*;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.LinkedList;

public class BrokenLine extends Geometry{
    LinkedHashSet<Point> points;

    public BrokenLine(Point p1, Point p2) {
        points = new LinkedHashSet<>();
        points.add(p1);
        points.add(p2);
    }

    public void addPoint(Point p) {
        points.add(p);
    }

    public Point getBarycentre (){
        int x = 0;
        int y = 0;
        for (Point p : points) {
            x+= p.getX();
            y+= p.getY();
        }
        int n = points.size();
        Point barycentre = new Point(x/n,x/n);
        return barycentre;
    }

    public void removeFirst() {
        if (points.size() > 2) {
            points.removeFirst();
        }
        else {
            throw new IllegalArgumentException("Il doit y avoir plus de deux points ");
        }
    }

    public void draw(SimpleDrawer simpleDrawer) {
        boolean first = false;
        Point lastPoint = null;
        for (Point p : points) {
            if (first) {
                simpleDrawer.drawLineSegment(lastPoint.getX(), lastPoint.getY(), p.getX(), p.getY());
            } else {
                first = true;
            }
            lastPoint = p;
        }
    }

    @Override
    public String toString() {
        String s = "";
        for (Point p : points) {
            s += "; " + p.toString();
        }
        return this.getNom() + s;
    }
}

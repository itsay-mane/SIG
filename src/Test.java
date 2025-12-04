public class Test {
    public static void main(String[] args) {
        Point point1 = new Point(0, 0);
        Point point2 = new Point(0, 100);
        Point point3 = new Point(100, 100);
        Point point4 = new Point(100, 0);
        BrokenLine brokenLine = new BrokenLine(point1, point2);
        brokenLine.addPoint(point3);
        brokenLine.addPoint(point4);
        brokenLine.addPoint(point1);
        brokenLine.addPoint(point1);
        System.out.println(brokenLine);
        System.out.println("barycentre :" + brokenLine.getBarycentre());
        SIG sig = new SIG();
        sig.add(point1);
        sig.add(brokenLine);
        System.out.println(sig);
        Drawable toDraw = sig;
        new GeometricPainter ( toDraw ) ;
    }
}

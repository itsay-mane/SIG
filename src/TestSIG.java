public class TestSIG {
    public static void main(String[] args) {
        SIG sig = new SIG();
        Point point = new Point(0,10);
        BrokenLine brokenLine = new BrokenLine(
                new Point (0, 100),
                new Point (100,0));
        sig.add(point);
        sig.add(brokenLine);
        System.out.println(sig);
    }
}

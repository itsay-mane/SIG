import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

public class SIG implements Drawable {

    Map<String, Geometry> sig = new HashMap<>();

    public void add(Geometry geometry) {
        if (sig.containsKey(geometry.getNom())) {
            throw new IllegalArgumentException("Geometry already exists");
        }
        sig.put(geometry.getNom(), geometry);
    }

    public Geometry getGeometry(String name) {
        if (sig.containsKey(name)) {
            return sig.get(name);
        }
        return null;
    }

    public Iterator<String> nameIterator(){
        return sig.keySet().iterator();
    }

    public Iterator<Geometry> geometryIterator(){
        return sig.values().iterator();
    }

    @Override
    public String toString() {
        String s = "";
        Iterator<Geometry> it = geometryIterator();
        while (it.hasNext()) {
            s += " [" + it.next().toString() + "] \n";
        }
        return s;
    }

    @Override
    public void draw(SimpleDrawer simpleDrawer) {
        Iterator<Geometry> it = geometryIterator();
        while(it.hasNext()) {
            it.next().draw(simpleDrawer);
        }
    }
}

import java.awt.*;

public abstract class Geometry implements Drawable {
    private String nom;
    private Point barycentre;
    private static int countGeometries = 0;

    public Geometry(String nom) {
        this.nom = nom;
    }
    public Geometry() {
        this.nom = "NameAuto" + countGeometries++;
    }

    String  getNom() {
        return nom;
    }

    public void setNom(String nom){
        this.nom = nom;
    }

    public abstract Point getBarycentre();

    public void setBarycentre(){
        this.barycentre = getBarycentre();
    };

    public void setBarycentre(Point barycentre){
        this.barycentre = barycentre;
    }

    @Override
    public String toString(){
        return nom + " barycentre: " + barycentre;
    }
}

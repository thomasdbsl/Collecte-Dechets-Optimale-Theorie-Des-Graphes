package graphe;

public class CentredeTri extends Sommet { // classe representant le centre de tri qui herite de sommet
    public CentredeTri(String nom) { // constructeur
        super(nom, 12); // appelle le constructeur de sommet avec numero fixe a 12
    }
    public String toString() { // methode d affichage
        return "centre de tri : " + this.getNom();
    }
}

package UtilisateurP;

public class Maison { // classe representant une maison dans le contexte utilisateur
    private int distance; // poids de l'arc entre chaque maison
    private String depart; // maison de départ
    private String arrivee; //maison d'arriver
    private String sens; // sens H02
    private String zone; // HO3

    public Maison(int distance, String depart, String arrivee, String sens, String zone) { // constructeur
        this.distance = distance; // initialise la distance
        this.depart = depart; // initialise le depart
        this.arrivee = arrivee; // initialise l arrivee
        this.sens = sens; // initialise le sens
        this.zone = zone; // initialise la zone
    }
    public int getDistance() { return distance; } // renvoie la distance
    public String getDepart() { return depart; } // renvoie le depart
    public String getArrivee() { return arrivee; } // renvoie l arrivee
    public String getSens() { return sens; } // renvoie le sens
    public String getZone() { return zone; } // renvoie la zone

    @Override
    public String toString() { // methode d affichage
        return distance + ";" + depart + ";" + arrivee + ";" + sens + ";" + zone; }
}

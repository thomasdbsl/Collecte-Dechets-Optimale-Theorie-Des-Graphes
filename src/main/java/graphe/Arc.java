package graphe;

import graphe.Sommet;

public class Arc { // classe representant une arete/arc du graphe
    private Sommet depart; // sommet de depart
    private Sommet arrivee; // sommet d arrivee
    private int distance; // poids de l arc
    private String sens = ""; // sens eventuel de circulation(H02,HO3)
    private String typeVoie = ""; // type de voie (su, ds1, ds2)
    public Arc(Sommet depart, Sommet arrivee, int distance) { // constructeur H01
        this.depart = depart; // initialise le depart
        this.arrivee = arrivee; // initialise l arrivee
        this.distance = distance; // initialise  le poids
    }
    public Arc(Sommet depart, Sommet arrivee, int distance, String sens) { // constructeur HO2
        this.depart = depart;
        this.arrivee = arrivee;
        this.distance = distance;
        this.sens = sens; // initialise le sens
    }
    public Arc(Sommet depart, Sommet arrivee, int distance, String sens, String typeVoie) { // constructeur H03
        this.depart = depart;
        this.arrivee = arrivee;
        this.distance = distance;
        this.sens = sens;
        this.typeVoie = typeVoie; // initialise le type de voie
    }
    public String getSens() { return sens; } // renvoie le sens
    public String getTypeVoie() { return typeVoie; } // renvoie le type de voie
    public String toString() { // methode d affichage
        return depart.getNom() + " -> " + arrivee.getNom()
                + " (" + distance + ", sens=" + sens + ", voie=" + typeVoie + ")";
    }
    public Sommet getDepart() { // getter du depart
        return depart; // renvoie depart
    }
    public Sommet getArrivee() { // getter de l arrivee
        return arrivee; // renvoie arrivee
    }
    public int getDistance() { // getter distance
        return distance; // renvoie la distance
    }
}

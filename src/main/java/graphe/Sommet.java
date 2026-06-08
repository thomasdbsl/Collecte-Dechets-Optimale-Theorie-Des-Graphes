package graphe;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Sommet { // classe representant un sommet du graphe
    private String rue; // nom de la rue
    private int numero; // numero de l habitation
    private int contenance = 0; // quantite dechets associee au sommet theme3
    public int getContenance() { return contenance; } // retourne la contenance
    public void setContenance(int c) { this.contenance = c; } // modifie la contenance
    private ArrayList<Arc> aretes; // liste des arcs sortants du sommet
    public Sommet(String rue, int numero) { // constructeur avec rue et numero
        this.rue = rue; // enregistre la rue
        this.numero = numero; // enregistre le numero
        this.aretes = new ArrayList<>(); // initialise la liste des aretes
    }
    public void addArete(Arc a) { // ajoute une arete au sommet
        this.aretes.add(a); // insertion dans la liste avec fonction add
    }
    public String getNom() { // retourne le nom unique du sommet
        return rue + "_" + numero; // sous la forme rue_numero
    }
    public ArrayList<Arc> getAretes() { // retourne la liste des aretes sortantes
        return this.aretes;
    }
    public String getRue() { return rue; } // getter de la rue
    public int getNumero() { return numero; } // getter du numero
    @Override
    public String toString() { // methode d affichage
        return getNom(); // renvoie le nom du sommet
    }
}

package UtilisateurP;
import java.util.ArrayList;
public class Utilisateur { // classe representant un utilisateur contenant plusieurs maisons
    private ArrayList<Maison> maisons; // liste des maisons associees a l utilisateur
    public Utilisateur() { // constructeur
        this.maisons = new ArrayList<>(); // creation de la liste vide
    }
    public void ajouterMaison(Maison m) { // ajoute une maison a l utilisateur
        maisons.add(m); // insertion dans la liste par la fonction add
    }
    public ArrayList<Maison> getMaisons() { // retourne la liste complete des maisons
        return maisons;
    }
    public boolean estVide() { // verifie si l utilisateur n a aucune maison
        return maisons.isEmpty(); // renvoie vrai si liste vide
    }
    public Maison getMaison(int index) { // retourne une maison par son indice
        return maisons.get(index); // acces direct dans la liste
    }

}

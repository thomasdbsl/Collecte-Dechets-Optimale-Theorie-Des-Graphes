package theme3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Communes { // classe representant l ensemble des secteurs
    private ArrayList<Secteurs> secteurs = new ArrayList(); // liste des objets secteurs
    private int[][] adjacence; // matrice d adjacence des secteurs
    public Communes(String fichier) throws IOException { // constructeur avec le nom du fichier en entree
        this.lireFichier(fichier); // lecture et construction des donnees
    }
    private void lireFichier(String fichier) throws IOException { // lit et parcour tout le fichier
        BufferedReader br = new BufferedReader(new FileReader(fichier)); // ouverture fichier
        String premiereLigne = br.readLine(); // lit les  ligne
        if (premiereLigne != null) { // si fichier non vide
            int nb = Integer.parseInt(premiereLigne.trim()); // nombre total de secteurs
            this.adjacence = new int[nb][nb]; // creation matrice adjacence
            // creation des secteurs
            for(int i = 0; i < nb; ++i) {
                String ligne = br.readLine().trim(); // lit une ligne
                String[] parts = ligne.split(" ", 2); // separer code et nom
                String code = parts[0]; // code du secteur
                String nom = parts.length > 1 ? parts[1] : ""; // nom ou vide
                this.secteurs.add(new Secteurs(i, code, nom)); // ajout secteur
            }
            // lecture matrice adjacente
            for(int i = 0; i < nb; ++i) {
                String ligne = br.readLine(); // lit ligne
                if (ligne == null) {
                    break; // fin
                }
                String[] vals = ligne.trim().split("\\s+"); // affiche zero ou 1
                for(int j = 0; j < nb && j < vals.length; ++j) { //
                    this.adjacence[i][j] = Integer.parseInt(vals[j]); // remplissage
                }
            }
            br.close(); // fermeture fichier
        }
    }
    public List<Integer> getVoisins(int s) {
        List<Integer> voisins = new ArrayList(); // liste resultat

        for(int i = 0; i < this.secteurs.size(); ++i) {
            if (this.adjacence[s][i] == 1) { // si case vaut 1 = adjacent
                voisins.add(i); // ajout du voisin
            }
        }
        return voisins; // renvoie la liste
    }

    // genere des quantites de dechets aleatoires pour chaque secteur
    public void genererDechetsAleatoires(int min, int max) {
        for(Secteurs s : this.secteurs) { // parcours des secteurs
            int qte = (int)(Math.random() * (double)(max - min + 1)) + min; // aleatoire
            s.setQuantiteDechets(qte); // affectation
        }
    }
    public ArrayList<Secteurs> getSecteurs() { // retourne liste des secteurs
        return this.secteurs;
    }
    public Secteurs getSecteur(int i) { // retourne un secteur par indice
        return this.secteurs.get(i);
    }
    // affichage  des secteurs et de la matrice pour verification
    public void afficher() {
        System.out.println("liste des secteurs :"); // titre
        // affichage des secteurs
        for (int i = 0; i < secteurs.size(); i++) {
            Secteurs s = secteurs.get(i);
            char lettre = (char) ('A' + i); // conversion en lettre
            System.out.println(lettre + " : " + s.getNom() + " - (" + s.getQuantiteDechets() + " tonnes)");
        }

        System.out.println("\nmatrice d adjacence :\n"); // titre matrice
        System.out.print("     "); // espaces de depart
        for (int i = 0; i < secteurs.size(); i++) {
            char lettre = (char) ('A' + i); // en tete ligne
            System.out.print(lettre + " ");
        }
        System.out.println();
        // affichage de la matrice
        for (int i = 0; i < secteurs.size(); i++) {
            char ligne = (char) ('A' + i);
            System.out.print(ligne + " :  ");
            for (int j = 0; j < secteurs.size(); j++) {
                System.out.print(adjacence[i][j] + " "); // 0 ou 1
            }
            System.out.println(); // retour ligne
        }
    }
    public int[][] getMatrice() { // retourne la matrice adjacence
        return this.adjacence;
    }
}

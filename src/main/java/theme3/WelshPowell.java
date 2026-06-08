package theme3;
import java.util.Arrays;
import java.util.List;

public class WelshPowell {

    public static int[] colorierSimple(int[][] adj) {
        int n = adj.length;
        int[] couleur = new int[n];
        Arrays.fill(couleur, -1);

        Integer[] sommets = new Integer[n];
        for(int i = 0; i < n; ++i) sommets[i] = i;

        // tri des sommets par degre decroissant pour l algorithme glouton
        Arrays.sort(sommets, (a, b) -> deg(adj, b) - deg(adj, a));

        int couleurActuelle = 1;

        // boucle tant qu il reste des sommets sans couleur
        while (resteDesSommetsNonColories(couleur)) {
            for (int i = 0; i < n; i++) {
                int s = sommets[i];
                if (couleur[s] == -1) {
                    boolean estVoisinMemeCouleur = false;
                    // verification des voisins pour ne pas avoir la meme couleur
                    for (int j = 0; j < n; j++) {
                        if (couleur[j] == couleurActuelle && adjacent(adj, s, j)) {
                            estVoisinMemeCouleur = true;
                            break;
                        }
                    }
                    // si aucune collision on assigne la couleur
                    if (!estVoisinMemeCouleur) {
                        couleur[s] = couleurActuelle;
                    }
                }
            }
            couleurActuelle++;
        }
        return couleur;
    }
    public static int[] colorierContrainte(int[][] adj, List<Secteurs> listeSecteurs, int capaciteMaxJour) {
        int n = adj.length;

        String RESET = "\u001B[0m";
        String ROUGE = "\u001B[31m";


        // verification initiale pour eviter une boucle infinie si un secteur est trop lourd
        for (Secteurs s : listeSecteurs) {
            if (s.getQuantiteDechets() > capaciteMaxJour) {
                System.out.println(ROUGE + "\n/!\\ SURCHARGE /!\\" + RESET);
                System.out.println("le secteur " + s.getCode() + " contient " + s.getQuantiteDechets() + " tonnes");
                System.out.println("c'est supérieur à la capacité totale de votre flotte (" + capaciteMaxJour + ")");
                System.out.println(ROUGE + "impossible de planifier, augmentez le nombre de camions ou leur capacité" + RESET);
                return new int[0];
            }
        }

        int[] couleur = new int[n];
        Arrays.fill(couleur, -1);
        Integer[] sommets = new Integer[n];
        for(int i = 0; i < n; ++i) sommets[i] = i;

        // tri des sommets par degre decroissant
        Arrays.sort(sommets, (a, b) -> deg(adj, b) - deg(adj, a));

        int couleurActuelle = 1;

        while (resteDesSommetsNonColories(couleur)) {
            int chargeActuelleDuJour = 0;
            boolean auMoinsUnSecteurAjoute = false;
            for (int i = 0; i < n; ++i) {
                int s = sommets[i];

                if (couleur[s] == -1) {
                    boolean adjacentAuMemeJour = false;
                    // verification contrainte d adjacence
                    for (int j = 0; j < n; ++j) {
                        if (couleur[j] == couleurActuelle && adjacent(adj, s, j)) {
                            adjacentAuMemeJour = true;
                            break;
                        }
                    }

                    int poidsSecteur = listeSecteurs.get(s).getQuantiteDechets();
                    // verification contrainte de capacite du camion
                    boolean surcharge = (chargeActuelleDuJour + poidsSecteur > capaciteMaxJour);

                    // si pas de voisin meme couleur et pas de surcharge on valide
                    if (!adjacentAuMemeJour && !surcharge) {
                        couleur[s] = couleurActuelle;
                        chargeActuelleDuJour += poidsSecteur;
                        auMoinsUnSecteurAjoute = true;
                    }
                }
            }
            couleurActuelle++;
        }
        return couleur;
    }
    // verifie si le tableau contient encore des sommets non colories
    private static boolean resteDesSommetsNonColories(int[] tab) {
        if (tab.length == 0) return false;
        for (int c : tab) if (c == -1) return true;
        return false;
    }
    // calcule le degre d un sommet
    private static int deg(int[][] adj, int s) {
        int d = 0;
        for (int x : adj[s]) d += x;
        return d;
    }
    // verifie si deux sommets sont relies dans la matrice d adjacence
    private static boolean adjacent(int[][] adj, int s1, int s2) {
        return adj[s1][s2] == 1;
    }
}

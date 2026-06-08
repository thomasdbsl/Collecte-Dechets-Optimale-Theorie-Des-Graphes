package Scenario;
import graphe.*;

import theme1.*;
import java.util.ArrayList;

public abstract class scenario {

    protected Reseau reseau = new Reseau();

    /**
     * Méthode exécutée par le Main.
     */
    public abstract void executer() throws Exception;

    /**
     * Charge contenance depuis fichier/contenance
     */
    public void chargerContenances() throws Exception {
        reseau.chargerContenances("data/contenance");
    }

    /**
     * Charge une tournée depuis un fichier.
     */
    protected ArrayList<Sommet> chargerTournee(String filename) throws Exception {
        return ListeDemande.lireTournee("data/tournee/" + filename, reseau);
    }

    /**
     * Affichage d’un itinéraire MST avec contenance par arête
     */
    protected void afficherTourneeAvecContenance(Itineraire t, int C) {

        System.out.println("Départ : " + t.depart.getNom());
        System.out.println("Arrivée : " + t.arrivee.getNom());
        System.out.println("Chemin :");

        int charge = 0;

        for (Arc a : t.aretes) {
            int c = a.getArrivee().getContenance();
            System.out.print("   " + a.getDepart().getNom()
                    + " -> " + a.getArrivee().getNom()
                    + " (" + a.getDistance() + ")");

            if (c > 0) System.out.print(" [contenance = " + c + "]");

            charge += c;

            System.out.println();
        }

        System.out.println("Charge totale : " + charge + " / " + C);
        System.out.println("Distance totale : " + t.getDistanceTotale() + " mètres");
    }
}

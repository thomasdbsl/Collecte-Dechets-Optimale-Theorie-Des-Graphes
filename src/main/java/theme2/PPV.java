package theme2;

import graphe.*;
import theme1.Itineraire;

import java.util.*;

public class PPV {

    private Reseau reseau;
    private Scanner sc;

    public PPV(Reseau reseau, Scanner sc) {
        this.reseau = reseau;
        this.sc = sc;
    }

    public void executerPPV() throws Exception {
        String RESET = "\u001B[0m";
        String ROUGE = "\u001B[31m";
        String BLEU  = "\u001B[34m";

        System.out.println(BLEU + "\nPlus Proche Voisin (PPV)");

        // Charger le réseau
        reseau.chargerDepuisFichier("data/rues.txt");

        // Centre de tri
        Sommet centre = reseau.getSommet("CentreTri", 12);
        if (centre == null) {
            System.out.println(ROUGE + "centre de tri introuvable." + RESET);
            return;
        }

        // Charger les points de collecte
        System.out.print("Nom du fichier tournée : ");
        String f = sc.nextLine();
        ArrayList<Sommet> points = chargerTournee(f);

        if (points.isEmpty()) {
            System.out.println(ROUGE + "aucun point de collecte chargé." + RESET);
            return;
        }

        // Liste centre + points
        ArrayList<Sommet> sommets = new ArrayList<>();
        sommets.add(centre);
        sommets.addAll(points);

        int n = sommets.size();
        long[][] dist = new long[n][n];

        System.out.println("\nCalcul des distances (avec Dijkstra)…");

        // Construction de la matrice des distances
        for (int i = 0; i < n; i++) {
            Sommet si = sommets.get(i);

            for (int j = 0; j < n; j++) {
                Sommet sj = sommets.get(j);

                // Distance vers soi-même → 0 (et surtout pas d'affichage d'erreur)
                if (i == j) {
                    dist[i][j] = 0;
                    continue;
                }

                // Calcul du plus court chemin
                Itineraire it = Itineraire.Dijkstra(reseau, si, sj);

                if (it == null) {
                    System.out.println("❌ Impossible de relier : " + si.getNom() + " et " + sj.getNom());
                    return;
                }

                dist[i][j] = it.getDistanceTotale();
            }
        }

        // PPV glouton pour déterminer l'ordre
        ArrayList<Sommet> ordre = new ArrayList<>();
        HashSet<Sommet> nonVisites = new HashSet<>(points);

        Sommet actuel = centre;
        ordre.add(actuel);

        System.out.println("\nConstruction de la tournée PP");

        while (!nonVisites.isEmpty()) {

            Sommet best = null;
            long bestD = Long.MAX_VALUE;

            int iAct = sommets.indexOf(actuel);

            // Choisir le point non visité le plus proche
            for (Sommet s : nonVisites) {
                int j = sommets.indexOf(s);
                long d = dist[iAct][j];

                if (d < bestD) {
                    bestD = d;
                    best = s;
                }
            }

            ordre.add(best);
            nonVisites.remove(best);
            actuel = best;
        }

        // Retour final au centre
        ordre.add(centre);

        // Reconstruction finale du trajet réel
        ArrayList<Arc> arcs = new ArrayList<>();

        System.out.println("\nReconstruction du trajet réel…");

        for (int i = 0; i < ordre.size() - 1; i++) {
            Itineraire it = Itineraire.Dijkstra(reseau, ordre.get(i), ordre.get(i + 1));
            arcs.addAll(it.aretes);
        }

        Itineraire resultat = new Itineraire(centre, centre, arcs);

        // Affichage final
        System.out.println("\n--- Tournée PPV Finale ---");
        for (Sommet s : ordre) {
            System.out.print(s.getNom() + " -> ");
        }

        System.out.println("\n\nDistance totale : " + resultat.getDistanceTotale() + " m\n");
    }


    // Chargement du fichier de tournée
    private ArrayList<Sommet> chargerTournee(String fichier) {

        ArrayList<Sommet> points = new ArrayList<>();

        try (Scanner file = new Scanner(new java.io.File("data/tournee/" + fichier))) {

            while (file.hasNext()) {
                String rue = file.next();
                int num = file.nextInt();

                Sommet s = reseau.getSommet(rue, num);

                if (s != null) {
                    points.add(s);
                } else {
                    System.out.println("⚠️ Point ignoré : " + rue + "_" + num);
                }
            }

        } catch (Exception e) {
            System.out.println("❌ Fichier de tournée introuvable.");
        }

        return points;
    }
}
package theme2;

import graphe.*;
import theme1.Itineraire;

import java.util.*;

public class MST {

    private Reseau reseau;
    private Scanner sc;

    public MST(Reseau reseau, Scanner sc) {
        this.reseau = reseau;
        this.sc = sc;
    }

    public void executerMST() throws Exception {

        System.out.println("\n--- MST (Arbre couvrant minimal) ---");

        System.out.println("1 - Non orienté");
        System.out.println("2 - Orienté");
        System.out.println("3 - Mixte");
        System.out.print("Votre choix : ");
        int hypo = sc.nextInt();
        sc.nextLine();

        switch (hypo) {
            case 1:
                reseau.chargerDepuisFichier("data/rues.txt");
                break;
            case 2:
                reseau.chargerDepuisFichierOriente("data/rues.txt");
                break;
            case 3:
                reseau.chargerDepuisFichierMixte("data/rues.txt");
                break;
            default:
                System.out.println("Choix invalide");
                return;
        }

        chargerContenances();

        Sommet centre = reseau.getSommet("CentreTri", 12);

        System.out.print("Nom du fichier tournée : ");
        String f = sc.nextLine();
        ArrayList<Sommet> points = chargerTournee(f);

        System.out.print("Capacité max du camion : ");
        int C = sc.nextInt();
        sc.nextLine();

        ArrayList<Itineraire> tours = construireTourneesMST(reseau, centre, points, C);

        if (tours == null || tours.isEmpty()) {
            System.out.println("Impossible de construire les tournées.");
            return;
        }

        int k = 1;
        for (Itineraire t : tours) {
            System.out.println("\n--- Tournée " + k + " ---");
            afficherTourneeAvecContenance(t, C);
            k++;
        }
    }


    // =============== MST complet + reconstruction ===============

    private ArrayList<Itineraire> construireTourneesMST(
            Reseau r, Sommet centre, ArrayList<Sommet> points, int C) {

        ArrayList<Sommet> nodes = new ArrayList<>();
        nodes.add(centre);
        nodes.addAll(points);

        int n = nodes.size();
        if (n <= 1) return new ArrayList<>();

        int[][] dist = new int[n][n];

        // Distances via Dijkstra
        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], Integer.MAX_VALUE);
            dist[i][i] = 0;
        }

        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {

                Itineraire it = Itineraire.Dijkstra(r, nodes.get(i), nodes.get(j));
                if (it == null) return null;

                int d = it.getDistanceTotale();
                dist[i][j] = d;
                dist[j][i] = d;
            }
        }

        // Algorithme de Prim
        int[] key = new int[n];
        int[] parent = new int[n];
        boolean[] inMST = new boolean[n];

        Arrays.fill(key, Integer.MAX_VALUE);
        key[0] = 0;

        Arrays.fill(parent, -1);

        for (int k = 0; k < n - 1; k++) {

            int u = -1, best = Integer.MAX_VALUE;

            for (int i = 0; i < n; i++) {
                if (!inMST[i] && key[i] < best) {
                    best = key[i];
                    u = i;
                }
            }

            if (u == -1) break;
            inMST[u] = true;

            for (int v = 0; v < n; v++) {
                if (!inMST[v] && dist[u][v] < key[v]) {
                    key[v] = dist[u][v];
                    parent[v] = u;
                }
            }
        }

        // Construction du graphe MST
        ArrayList<Integer>[] adj = new ArrayList[n];
        for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();

        for (int v = 1; v < n; v++) {
            if (parent[v] != -1) {
                adj[parent[v]].add(v);
                adj[v].add(parent[v]);
            }
        }

        // Parcours DFS préfixe
        ArrayList<Integer> ordre = new ArrayList<>();
        dfsOrder(0, -1, adj, ordre);

        // Découpage en tournées selon capacité
        ArrayList<ArrayList<Sommet>> groupes = new ArrayList<>();
        ArrayList<Sommet> courant = new ArrayList<>();
        courant.add(centre);

        int charge = 0;

        for (int idx : ordre) {
            if (idx == 0) continue;

            Sommet s = nodes.get(idx);
            int c = s.getContenance();

            if (charge + c > C && courant.size() > 1) {
                courant.add(centre);
                groupes.add(courant);
                courant = new ArrayList<>();
                courant.add(centre);
                charge = 0;
            }

            charge += c;
            courant.add(s);
        }

        if (courant.size() > 1) {
            courant.add(centre);
            groupes.add(courant);
        }

        // Reconstruction sur le graphe réel
        ArrayList<Itineraire> res = new ArrayList<>();

        for (ArrayList<Sommet> g : groupes) {
            ArrayList<Arc> arcs = new ArrayList<>();

            for (int i = 0; i < g.size() - 1; i++) {
                Itineraire seg = Itineraire.Dijkstra(r, g.get(i), g.get(i + 1));
                arcs.addAll(seg.aretes);
            }

            res.add(new Itineraire(g.get(0), g.get(g.size() - 1), arcs));
        }

        return res;
    }

    private void dfsOrder(int u, int parent,
                          ArrayList<Integer>[] adj,
                          ArrayList<Integer> ordre) {

        ordre.add(u);
        for (int v : adj[u]) {
            if (v != parent) dfsOrder(v, u, adj, ordre);
        }
    }


    // =============== Méthodes utilitaires ===============

    private void afficherTourneeAvecContenance(Itineraire it, int C) {
        System.out.println("Distance : " + it.getDistanceTotale() + " m");
        System.out.println("Contenance max : " + C);
    }
    public void chargerContenances() throws Exception {
        reseau.chargerContenances("data/contenance");
    }


    private ArrayList<Sommet> chargerTournee(String fichier) throws Exception {

        ArrayList<Sommet> points = new ArrayList<>();

        Scanner file = null;
        try {
            file = new Scanner(new java.io.File("data/tournee/" + fichier));
        } catch (Exception e) {
            System.out.println("❌ Erreur : fichier tournée introuvable.");
            return points;
        }

        while (file.hasNext()) {
            String nom = file.next();
            int num = file.nextInt();
            Sommet s = reseau.getSommet(nom, num);
            if (s != null) points.add(s);
        }

        file.close();
        return points;
    }
}

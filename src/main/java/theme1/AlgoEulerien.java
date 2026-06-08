package theme1;

import graphe.*;
import java.util.*;

public class AlgoEulerien {

    //   HYPOTHÈSE 1 : NON ORIENTÉ (Rues à double sens)

    public static Itineraire resoudreHO1(Reseau reseau, Sommet depart) {
        // 1. Identifier les sommets impairs
        List<Sommet> impairs = new ArrayList<>();
        // On utilise getSommets() qui renvoie une Collection<Sommet>
        for (Sommet s : reseau.getSommets()) {
            if (s.getAretes().size() % 2 != 0) impairs.add(s);
        }

        System.out.println("-> Analyse H01 : " + impairs.size() + " sommets impairs détectés.");

        // 2. Équilibrer le graphe si nécessaire
        if (!impairs.isEmpty()) {
            equilibrerGrapheNonOriente(reseau, impairs);
        }

        // 3. Hierholzer
        return hierholzerNonOriente(reseau, depart);
    }

    private static void equilibrerGrapheNonOriente(Reseau r, List<Sommet> impairs) {
        System.out.println("-> Correction : Ajout de chemins virtuels...");
        
        while (!impairs.isEmpty()) {
            Sommet u = impairs.remove(0);
            Sommet bestV = null;
            Itineraire bestChemin = null;
            int minDst = Integer.MAX_VALUE;

            for (Sommet v : impairs) {
                // On utilise ta classe Itineraire existante
                Itineraire it = Itineraire.Dijkstra(r, u, v);
                if (it != null && it.getDistanceTotale() < minDst) {
                    minDst = it.getDistanceTotale();
                    bestChemin = it;
                    bestV = v;
                }
            }

            if (bestV != null && bestChemin != null) {
                impairs.remove(bestV);
                // On ajoute les arêtes virtuelles dans le graphe
                // Attention : ta méthode ajouterArete prend (dist, rueA, numA, rueB, numB)
                for (Arc a : bestChemin.aretes) {
                    r.ajouterArete(a.getDistance(), 
                                   a.getDepart().getRue(), a.getDepart().getNumero(),
                                   a.getArrivee().getRue(), a.getArrivee().getNumero());
                }
            }
        }
    }

    private static Itineraire hierholzerNonOriente(Reseau r, Sommet depart) {
        // On copie les arêtes dans une Map locale pour les "consommer"
        HashMap<Sommet, ArrayList<Arc>> adj = new HashMap<>();
        for (Sommet s : r.getSommets()) {
            adj.put(s, new ArrayList<>(s.getAretes()));
        }

        Stack<Sommet> stack = new Stack<>();
        ArrayList<Sommet> circuit = new ArrayList<>();
        stack.push(depart);

        while (!stack.isEmpty()) {
            Sommet u = stack.peek();
            if (adj.containsKey(u) && !adj.get(u).isEmpty()) {
                Arc a = adj.get(u).get(0);
                Sommet v = a.getArrivee();
                
                // Supprimer l'aller
                adj.get(u).remove(a);
                // Supprimer le retour (car non orienté)
                supprimerAreteInverse(adj, v, u);
                
                stack.push(v);
            } else {
                circuit.add(stack.pop());
            }
        }
        
        Collections.reverse(circuit);
        return construireResultat(circuit);
    }

    private static void supprimerAreteInverse(HashMap<Sommet, ArrayList<Arc>> adj, Sommet u, Sommet v) {
        if (!adj.containsKey(u)) return;
        for (int i=0; i<adj.get(u).size(); i++) {
            if (adj.get(u).get(i).getArrivee() == v) { // Comparaison de référence ou d'objet
                adj.get(u).remove(i);
                return;
            }
        }
    }

    // =========================================================================
    //   HYPOTHÈSE 2 : ORIENTÉ (Sens Uniques)
    // =========================================================================

    public static Itineraire resoudreHO2(Reseau reseau, Sommet depart) {
        HashMap<Sommet, Integer> balance = new HashMap<>();
        List<Sommet> deficit = new ArrayList<>();
        List<Sommet> excedent = new ArrayList<>();

        for(Sommet s : reseau.getSommets()) balance.put(s, 0);

        // Calcul des degrés entrants/sortants
        for(Sommet u : reseau.getSommets()) {
            for(Arc a : u.getAretes()) {
                balance.put(u, balance.get(u) + 1); // Sortie +1
                balance.put(a.getArrivee(), balance.get(a.getArrivee()) - 1); // Entrée -1
            }
        }

        for(Sommet s : balance.keySet()) {
            int b = balance.get(s);
            if(b > 0) for(int k=0; k<b; k++) excedent.add(s);
            else if (b < 0) for(int k=0; k<Math.abs(b); k++) deficit.add(s);
        }
        
        System.out.println("-> Analyse H02 : " + excedent.size() + " sommets déséquilibrés.");

        if (!excedent.isEmpty()) {
            equilibrerGrapheOriente(reseau, excedent, deficit);
        }

        return hierholzerOriente(reseau, depart);
    }

    private static void equilibrerGrapheOriente(Reseau r, List<Sommet> excedent, List<Sommet> deficit) {
        System.out.println("-> Correction : Ajout d'arcs virtuels...");
        
        while (!deficit.isEmpty() && !excedent.isEmpty()) {
            Sommet v = deficit.get(0);
            Sommet bestU = null;
            Itineraire bestIt = null;
            int minD = Integer.MAX_VALUE;

            for (Sommet u : excedent) {
                // On cherche un chemin de l'Excédent vers le Déficit
                Itineraire it = Itineraire.Dijkstra(r, u, v);
                if (it != null && it.getDistanceTotale() < minD) {
                    minD = it.getDistanceTotale();
                    bestIt = it;
                    bestU = u;
                }
            }

            if (bestU != null) {
                 deficit.remove(v);
                 excedent.remove(bestU);
                 for(Arc a : bestIt.aretes) {
                     // On triche en utilisant ajouterAreteOriente avec "G" pour créer un sens unique
                     r.ajouterAreteOriente(a.getDistance(), 
                             a.getDepart().getRue(), a.getDepart().getNumero(), "G",
                             a.getArrivee().getRue(), a.getArrivee().getNumero(), "D"); 
                 }
            } else {
                break; 
            }
        }
    }

    private static Itineraire hierholzerOriente(Reseau r, Sommet depart) {
        HashMap<Sommet, ArrayList<Arc>> adj = new HashMap<>();
        for (Sommet s : r.getSommets()) {
            adj.put(s, new ArrayList<>(s.getAretes()));
        }

        Stack<Sommet> stack = new Stack<>();
        ArrayList<Sommet> circuit = new ArrayList<>();
        stack.push(depart);

        while (!stack.isEmpty()) {
            Sommet u = stack.peek();
            if (adj.containsKey(u) && !adj.get(u).isEmpty()) {
                Arc a = adj.get(u).remove(0); // On retire juste l'arc sortant
                stack.push(a.getArrivee());
            } else {
                circuit.add(stack.pop());
            }
        }
        Collections.reverse(circuit);
        return construireResultat(circuit);
    }
    
    // Construit un objet Itineraire propre pour l'affichage
    private static Itineraire construireResultat(ArrayList<Sommet> sommets) {
        ArrayList<Arc> arcs = new ArrayList<>();
        if (sommets.isEmpty()) return null;
        
        for (int i = 0; i < sommets.size() - 1; i++) {
            Sommet u = sommets.get(i);
            Sommet v = sommets.get(i+1);
            // On recrée un arc visuel (distance 0 car c'est juste pour l'ordre)
            arcs.add(new Arc(u, v, 0)); 
        }
        return new Itineraire(sommets.get(0), sommets.get(sommets.size()-1), arcs);
    }
}

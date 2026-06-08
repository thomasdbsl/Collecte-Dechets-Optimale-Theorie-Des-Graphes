package theme1;
import graphe.Arc;
import graphe.Reseau;
import graphe.Sommet;
import java.util.*;
public class Itineraire { // classe representant un trajet dans le graphe
    public Sommet depart; // sommet de depart
    public Sommet arrivee; // sommet d arrivee
    public ArrayList<Arc> aretes; // liste ordonnee des arcs constituant l itineraire
    public Itineraire(Sommet depart, Sommet arrivee, ArrayList<Arc> aretes) { // constructeur
        this.depart = depart; // initialise depart
        this.arrivee = arrivee; // initialise arrivee
        this.aretes = aretes; // initialise la liste des arcs
    }
    public int getDistanceTotale() { // calcule la distance totale du trajet
        int d = 0;
        for (Arc a : aretes) d += a.getDistance(); // somme des distances des arcs
        return d;
    }
    public String toString() { // methode affichage
        StringBuilder sb = new StringBuilder(); // buffer de texte
        sb.append("depart : ").append(depart.getNom()).append("\n"); // affiche depart
        sb.append("arrivee : ").append(arrivee.getNom()).append("\n"); // affiche arrivee
        sb.append("distance totale : ").append(getDistanceTotale()).append("\n"); // distance
        sb.append("nombre d aretes : ").append(aretes.size()).append("\n"); // nb arcs
        sb.append("chemin :\n"); // titre
        for (Arc a : aretes) { // parcourir les arcs
            sb.append("   ").append(a.toString()).append("\n"); // afficher chaque arc
        }
        return sb.toString(); // renvoie tout le texte
    }
    public static Itineraire Dijkstra(Reseau reseau, Sommet depart, Sommet arrivee) { // algo dijkstra
        HashMap<String, Integer> dist = new HashMap<>(); // distance minimale connue
        HashMap<String, Arc> precedent = new HashMap<>(); // memorise l arc precedent pour reconstruire le chemin
        PriorityQueue<Sommet> pq = // file prioritaire ordonnee par plus petite distance
                new PriorityQueue<>(Comparator.comparingInt(s -> dist.get(s.getNom())));
        for (Sommet s : reseau.getSommets()) { // initialiser toutes les distances
            dist.put(s.getNom(), Integer.MAX_VALUE); // au depart distance infini
        }dist.put(depart.getNom(), 0); // distance de depart = 0
        pq.add(depart); // ajout du sommet depart dans la file
        while (!pq.isEmpty()) { // boucle principale
            Sommet courant = pq.poll(); // extrait le sommet avec la plus petite distance
            if (courant.getNom().equals(arrivee.getNom())) { // si on atteint la destination
                break; // on arrete
            }
            for (Arc a : courant.getAretes()) { // parcourir les arcs sortants
                Sommet voisin = a.getArrivee(); // sommet voisin
                int nouvelleDist = dist.get(courant.getNom()) + a.getDistance(); // nouvelle distance calculee
                if (nouvelleDist < dist.get(voisin.getNom())) { // si plus court chemin trouve
                    dist.put(voisin.getNom(), nouvelleDist); // mise a jour distance
                    precedent.put(voisin.getNom(), a); // stocke l arc qui mene au voisin
                    pq.add(voisin); // ajoute voisin a la file
                }}}
        if (!precedent.containsKey(arrivee.getNom())) { // pas de chemin
            return null;
        }
        ArrayList<Arc> chemin = new ArrayList<>(); // reconstruction du trajet
        String courant = arrivee.getNom();
        while (!courant.equals(depart.getNom())) { // remonte depuis l arrivee
            Arc a = precedent.get(courant); // arc precedent
            chemin.add(0, a); // ajout au debut
            courant = a.getDepart().getNom(); // remonter au sommet precedent
        }
        return new Itineraire(depart, arrivee, chemin); // creation de l itineraire final
    }

public static Itineraire tournee(Reseau r, Sommet centre, ArrayList<Sommet> liste) { // construit une tournee complete
        ArrayList<Arc> global = new ArrayList<>(); // contiendra la sequence totale des arcs
        Sommet actuel = centre; // on commence au centre de tri
        for (Sommet cible : liste) { // parcours de tous les points de collecte
            Itineraire it = Dijkstra(r, actuel, cible); // calcul du plus court chemin
            if (it == null || it.aretes == null || it.aretes.isEmpty()) { // erreur
                System.out.println("impossible d aller de " + actuel.getNom() + " a " + cible.getNom());
                return null;
            }
            global.addAll(it.aretes); // ajoute arcs du sous trajet
            actuel = cible; // met a jour point courant
        }
        Itineraire back = Dijkstra(r, actuel, centre); // retour au centre
        if (back == null || back.aretes == null || back.aretes.isEmpty()) { // impossible de revenir
            System.out.println("impossible de revenir au centre depuis " + actuel.getNom());
            return null;
        }
        global.addAll(back.aretes); // ajoute arcs du retour
        return new Itineraire(centre, centre, global); // renvoie tournee complete
    }
}

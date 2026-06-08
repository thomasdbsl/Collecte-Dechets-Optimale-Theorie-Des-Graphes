package graphe;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintStream;
import java.util.Collection;
import java.util.HashMap;
import java.util.Scanner;
public class Reseau { // classe representant tout le graphe
    private HashMap<String, Sommet> sommets = new HashMap(); // table des sommets possedant par une cle
    public CentredeTri centredeTri; // reference vers le centre de tri si present
    private String cle(String rue, int numero) { // construit une cle unique a partir de rue + numero
        return rue + " " + numero;
    }
    public Sommet ajouterSommet(String rue, int numero) { // ajoute un sommet si absent
        String key = this.cle(rue, numero); // genere la cle
        if (!this.sommets.containsKey(key)) { // si le sommet n existe pas
            this.sommets.put(key, new Sommet(rue, numero)); // creation et insertion
        }
        return this.sommets.get(key); // retourne le sommet associe
    }
    public void ajouterArete(int distance, String rueA, int numA, String rueB, int numB) { // ajoute une arete non orientee
        Sommet a = this.ajouterSommet(rueA, numA); // sommet depart
        Sommet b = this.ajouterSommet(rueB, numB); // sommet arrivee
        a.addArete(new Arc(a, b, distance, "", "")); // ajoute arc a -> b
        b.addArete(new Arc(b, a, distance, "", "")); // ajoute arc b -> a
    }
    public void ajouterAreteOriente(int distance, String rueA, int numA, String cote,
                                    String rueB, int numB, String unused) { // ajoute une arete orientee selon le cote
        Sommet a = this.ajouterSommet(rueA, numA);
        Sommet b = this.ajouterSommet(rueB, numB);
        switch(cote) { // selon le sens du fichier
            case "G": // sens a -> b
                a.addArete(new Arc(a, b, distance, "G", ""));
                break;
            case "D": // sens b -> a
                b.addArete(new Arc(b, a, distance, "D", ""));
                break;
            case "GD": // double sens
                a.addArete(new Arc(a, b, distance, "GD", ""));
                b.addArete(new Arc(b, a, distance, "GD", ""));
                break;
        }
    }
    public void ajouterAreteMixte(int distance, String rueA, int numA,
                                  String rueB, int numB, String typeVoie, String sensRamassage) { // ajoute arete mixte (ho3)
        Sommet a = this.ajouterSommet(rueA, numA);
        Sommet b = this.ajouterSommet(rueB, numB);
        switch(typeVoie) { // selon le type de voie indique
            case "SU": // sens unique
                a.addArete(new Arc(a, b, distance, sensRamassage, "SU")); // uniquement a -> b
                break;
            case "DS1": // double sens type 1
                if (sensRamassage.equals("G") || sensRamassage.equals("B")) // ramassage a gauche ou les deux
                    a.addArete(new Arc(a, b, distance, "G", "DS1"));
                if (sensRamassage.equals("D") || sensRamassage.equals("B")) // ramassage a droite ou les deux
                    b.addArete(new Arc(b, a, distance, "D", "DS1"));
                break;
            case "DS2": // double sens type 2
                a.addArete(new Arc(a, b, distance, "GD", "DS2")); // a -> b
                b.addArete(new Arc(b, a, distance, "GD", "DS2")); // b -> a
                break;
        }
    }
    public void chargerDepuisFichier(String fichier) throws Exception { // charge fichier non oriente
        BufferedReader br = new BufferedReader(new FileReader(fichier)); // ouverture du fichier
        String ligne;
        while((ligne = br.readLine()) != null) { // lecture ligne par ligne
            ligne = ligne.trim();
            if (!ligne.isEmpty()) { // ignore lignes vides
                try {
                    String[] t = ligne.split(";"); // separation des champs
                    int distance = Integer.parseInt(t[0].trim()); // lecture poids
                    String[] dep = t[1].trim().split(" "); // adresse depart
                    String rueA = dep[0];
                    int numA = Integer.parseInt(dep[1]);
                    String[] arr = t[2].trim().split(" "); // adresse arrivee
                    String rueB = arr[0];
                    int numB = Integer.parseInt(arr[1]);
                    this.ajouterArete(distance, rueA, numA, rueB, numB); // ajout de l arete
                } catch (Exception var12) { // ignore les erreurs de format
                }}}
        br.close(); // fermeture fichier
    }
    public Collection<Sommet> getSommets() { // retourne tous les sommets du graphe
        return this.sommets.values();
    }
    public Sommet getSommet(String rue, int numero) { // recherche un sommet par adresse
        String key = rue + " " + numero; // cle
        return this.sommets.get(key); // retourne le sommet si existe
    }
    public void afficher() { // affiche le graphe
        System.out.println("\naffichage du reseau \n");
        for (Sommet s : this.sommets.values()) { // pour chaque sommet
            System.out.println("sommet : " + s.getNom()); // affiche le nom
            if (s.getAretes().isEmpty()) { // aucun arc sortant
                System.out.println("aucune connexion");
            } else {
                for (Arc a : s.getAretes()) { // parcourt des arcs
                    String sens = a.getSens().isEmpty() ? "?" : a.getSens(); // sens inconnu
                    String voie = a.getTypeVoie().isEmpty() ? "?" : a.getTypeVoie(); // type inconnu
                    System.out.println("   -> " + a.getArrivee().getNom()
                            + "  [distance=" + a.getDistance()
                            + ", sens=" + sens
                            + ", voie=" + voie
                            + "]");}}
            System.out.println();
        }}
    public void chargerDepuisFichierOriente(String fichier) throws Exception { // charge fichier pour ho2
        BufferedReader br = new BufferedReader(new FileReader(fichier));
        String ligne;
        while((ligne = br.readLine()) != null) {
            ligne = ligne.trim();
            if (!ligne.isEmpty()) {
                String[] t = ligne.split(";");
                if (t.length >= 4) {
                    int distance = Integer.parseInt(t[0].trim());
                    String[] pa = t[1].trim().split(" ");
                    String rueA = pa[0];
                    int numA = Integer.parseInt(pa[1]);
                    String[] pb = t[2].trim().split(" ");
                    String rueB = pb[0];
                    int numB = Integer.parseInt(pb[1]);
                    String cote = t[3].trim(); // g, d, gd
                    this.ajouterAreteOriente(distance, rueA, numA, cote, rueB, numB, null); // ajout
                }}}
        br.close();
    }
    public void chargerDepuisFichierMixte(String fichier) throws Exception { // charge fichier pour ho3
        BufferedReader br = new BufferedReader(new FileReader(fichier));
        String ligne;
        while((ligne = br.readLine()) != null) {
            ligne = ligne.trim();
            if (!ligne.isEmpty()) {
                String[] t = ligne.split(";");
                if (t.length >= 5) {
                    int distance = Integer.parseInt(t[0].trim());
                    String[] pa = t[1].trim().split(" ");
                    String rueA = pa[0];
                    int numA = Integer.parseInt(pa[1]);
                    String[] pb = t[2].trim().split(" ");
                    String rueB = pb[0];
                    int numB = Integer.parseInt(pb[1]);
                    String sens = t[3].trim(); // sens g d gd
                    if (sens.equals("GD")) {
                        sens = "B";
                    }
                    String typeVoie = t[4].trim(); // su ds1 ds2
                    this.ajouterAreteMixte(distance, rueA, numA, rueB, numB, typeVoie, sens); // creation arc
                }}}
        br.close();
    }
    public void chargerContenances(String fichier) throws Exception { // charge quantite dechets sur sommets
        BufferedReader br = new BufferedReader(new FileReader(fichier));
        String ligne;
        while((ligne = br.readLine()) != null) {
            ligne = ligne.trim();
            if (!ligne.isEmpty()) {
                String[] t = ligne.split(";");
                if (t.length == 2) {
                    String[] p = t[0].trim().split(" ");
                    String rue = p[0];
                    int num = Integer.parseInt(p[1]);
                    int c = Integer.parseInt(t[1].trim()); // contenance
                    Sommet s = this.getSommet(rue, num); // recherche sommet
                    if (s != null) {
                        s.setContenance(c); // affecte contenance
                    }}}}
        br.close();
    }
    public static void main(String[] args) { // menu de test interne

        Scanner sc = new Scanner(System.in);
        int choix;
        do {
            System.out.println("1 - hypothese ho1 - non oriente");
            System.out.println("2 - hypothese ho2 - oriente");
            System.out.println("3 - hypothese ho3 - mixte");
            System.out.print("votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();
            switch (choix) {
                case 1: {
                    System.out.println("\n ho1 (non oriente)");

                    try {
                        Reseau r = new Reseau();
                        r.chargerDepuisFichier("data/test.txt");
                        r.afficher();
                    } catch (Exception e) {
                        System.out.println("erreur chargement ho1 : " + e.getMessage());
                    }
                    break;
                }
                case 2: {
                    System.out.println("\n ho2 (oriente) ");

                    try {
                        Reseau r = new Reseau();
                        r.chargerDepuisFichierOriente("data/test.txt");
                        r.afficher();
                    } catch (Exception e) {
                        System.out.println("erreur chargement ho2 : " + e.getMessage());
                    }
                    break;
                }
                case 3: {
                    System.out.println("\nho3 (mixte)");
                    try {
                        Reseau r = new Reseau();
                        r.chargerDepuisFichierMixte("data/test.txt");
                        r.afficher();
                    } catch (Exception e) {
                        System.out.println("erreur chargement ho3 : " + e.getMessage());
                    }
                    break;
                }
                case 4:
                    System.out.println("fin du test.txt.");
                    return;
                default:
                    System.out.println("choix invalide.");
            }
        } while (true);
    }
}

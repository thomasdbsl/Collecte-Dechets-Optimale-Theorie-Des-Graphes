package theme1; // paquet du theme 1

import graphe.Reseau;
import graphe.Sommet;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
public class ListeDemande { // classe pour la gestion des fichiers de tournee
    public static void genererFichiersTournees(String fichierSource, String dossierSortie) throws Exception {
        // fichierSource = rues.txt, dossierSortie = dossier ou seront crees les fichiers
        File dir = new File(dossierSortie);
        if (!dir.exists()) { // si dossier non existant
            dir.mkdirs(); // creation du dossier
        }
        BufferedReader br = new BufferedReader(new FileReader(fichierSource)); // ouverture du fichier source
        List<String> demandes = new ArrayList<>(); // liste des points de collecte a extraire
        String ligne;
        while ((ligne = br.readLine()) != null) { // lecture ligne par ligne
            ligne = ligne.trim(); // retire espaces
            if (!ligne.isEmpty()) { // ignore les lignes vides
                String[] t = ligne.split(";"); // separation par ;
                // format minimal attendu : distance ; rue numéro ; rue numéro
                if (t.length >= 3) {
                    // on prend lque les sommets d'arriver
                    String sommet = t[2].trim();
                    demandes.add(sommet); // ajout dans la liste
                }}}
        br.close(); // fermeture du fichier source
        // decoupage en paquets de 10 collectes
        int tourneeNum = 1;
        for (int i = 0; i < demandes.size(); i += 10) { // avance de 10 en 10
            int fin = Math.min(i + 10, demandes.size());
            List<String> groupe = demandes.subList(i, fin); // extrait bloc de 10 lignes
            String nomFichier = dossierSortie + "/tournee_" + tourneeNum + ".txt"; //nom du fichier cree
            BufferedWriter bw = new BufferedWriter(new FileWriter(nomFichier)); // creation fichier
            for (String d : groupe) {
                bw.write(d);//ecriture
                bw.newLine();
            }bw.close(); // ferme fichier
            tourneeNum++; // increment numero tournee
        }
    }
    // lit un fichier de tournee contenant des lignes sous le format "RueDuParc 3100"
    public static ArrayList<Sommet> lireTournee(String fichier, Reseau reseau) throws Exception {
        ArrayList<Sommet> liste = new ArrayList<>(); // liste resultat
        File f = new File(fichier); // representation fichier
        if (!f.exists()) { // si fichier absent
            System.out.println(" fichier introuvable : " + fichier);
            return liste; // renvoie liste vide
        }
        BufferedReader br = new BufferedReader(new FileReader(f)); // ouverture fichier
        String ligne;
        while ((ligne = br.readLine()) != null) { // lecture ligne par ligne
            ligne = ligne.trim(); // retire espaces inutiles
            if (!ligne.isEmpty()) { // ignore lignes vides
                String[] t = ligne.split(" "); // separation entre rue et numero
                if (t.length == 2) {
                    String rue = t[0]; // nom de la rue
                    int numero = Integer.parseInt(t[1]); // numero de la maison
                    Sommet s = reseau.getSommet(rue, numero); // recherche dans le reseau
                    if (s != null) // si sommet existe
                        liste.add(s); // ajout a la liste
                }}}
        br.close(); // fermeture fichier
        return liste; // renvoie liste de sommets a visiter
    }

}

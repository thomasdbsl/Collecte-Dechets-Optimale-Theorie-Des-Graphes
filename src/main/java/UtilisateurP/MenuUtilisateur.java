package UtilisateurP; // paquet du menu utilisateur

import theme3.Communes; // classe pour lire les communes
import theme3.WelshPowell; // algo de coloration welsh powell

import java.io.File; // gestion des fichiers
import java.io.FileWriter; // ecriture
import java.util.Scanner; // lecture clavier

public class MenuUtilisateur { // classe gerant le menu utilisateur
    private Utilisateur utilisateur; // objet utilisateur contenant des maisons
    private Scanner sc; // scanner pour lecture clavier
    public MenuUtilisateur(Scanner sc) { // constructeur
        this.utilisateur = new Utilisateur(); // creation de l utilisateur
        this.sc = sc; // sauvegarde du scanner
    }
    public void afficherMenu() { // menu principal
        int choix;do {
            System.out.println("\n=== MENU UTILISATEUR ==="); // affichage
            System.out.println("1 - Ajouter une maison dans le reseau");
            System.out.println("2 - Recherche d une maison dans une tournee");
            System.out.println("3 - Supprimer une maison d une tournee");
            System.out.println("4 - Voir jour de passage");
            System.out.println("5 - Retour");
            System.out.print("Votre choix : ");
            choix = lireEntier(); // lecture securisee
            switch (choix) { // redirection selon choix
                case 1: {
                    ajouterMaison(); // ajout maison
                    break;
                }
                case 2: {
                    rechercherMaisonDansTournees(); // recherche maison
                    break;
                } case 3: {
                    supprimerMaisonDansTournees(); // suppression maison
                    break;}
                case 4: {
                    rechercherJourCommune(); // calcul du jour via welsh powell
                    break;
                }
                case 5: {
                    return; // retour menu precedent
                }
                default: {
                    System.out.println("choix invalide."); // erreur saisie
                    break;
                }}} while (true); // boucle infinie jusqu au retour
    }

    private int lireEntier() { // fonction pour lire un entier sans erreur
        if (!sc.hasNextInt()) { // si ce n est pas un entier
            sc.nextLine();
            return -1; // valeur invalide
        }
        int x = sc.nextInt(); // lecture entier
        sc.nextLine();
        return x;
    }

    private void ajouterMaison() { // ajout d une maison dans rues.txt
        System.out.println("\n--- Ajouter une maison dans le reseau ---");
        System.out.print("Rue + numero (ex: RueDuParc 3100) : "); // saisie adresse
        String maison = sc.nextLine();
        System.out.print("Distance depuis CentreTri 12 : "); // saisie distance
        int distance = lireEntier();
        String sens;
        do { // boucle pour verifier la validite du sens
            System.out.print("Sens (G / D / GD) : ");
            sens = sc.nextLine().trim().toUpperCase();
        } while (!sens.equals("G") && !sens.equals("D") && !sens.equals("GD"));
        String zone;
        do { // verification du type de voie
            System.out.print("Zone (DS1 / DS2 / SU) : ");
            zone = sc.nextLine().trim().toUpperCase();
        } while (!zone.equals("DS1") && !zone.equals("DS2") && !zone.equals("SU"));
        String ligne = distance + ";CentreTri 12;" + maison + ";" + sens + ";" + zone; // creation ligne fichier
        String cheminFichier = "data/rues.txt"; // fichier cible
        try (FileWriter fw = new FileWriter(cheminFichier, true)) { // ouverture en mode ajout
            fw.write(ligne + "\n"); // ecriture
            System.out.println("maison ajoutee : " + ligne);
        } catch (Exception e) {
            System.out.println("erreur ecriture fichier : " + e.getMessage()); // erreur
        }}
    private void rechercherMaisonDansTournees() { // recherche dans les fichiers tournee
        System.out.print("Entrez la maison a rechercher (ex: RueDuParc 3100) : ");
        String recherche = sc.nextLine().trim();
        File dossier = new File("data/tournee"); // dossier contenant les tournees
        if (!dossier.exists() || !dossier.isDirectory()) { // verification dossier
            System.out.println("dossier des tournees introuvable.");
            return;}
        File[] fichiers = dossier.listFiles((dir, name) -> name.startsWith("tournee_") && name.endsWith(".txt"));
        boolean trouve = false;
        if (fichiers == null || fichiers.length == 0) {
            System.out.println("aucun fichier de tournee trouve.");
            return;}
        for (File f : fichiers) { // lecture de chaque fichier
            try (Scanner fic = new Scanner(f)) {
                int ligneNum = 1;
                while (fic.hasNextLine()) {
                    String ligne = fic.nextLine().trim();
                    if (ligne.equalsIgnoreCase(recherche)) { // maison trouvee
                        System.out.println("maison trouvee dans : " + f.getName()
                                + " (ligne " + ligneNum + ")");
                        trouve = true;}
                    ligneNum++;}} catch (Exception e) {
                System.out.println("erreur lecture fichier : " + f.getName());}}//verification aucune erreur
        if (!trouve) {// si on ne trouve pas
            System.out.println("maison introuvable dans toutes les tournees.");
        }
    }
    private void supprimerMaisonDansTournees() { // suppression maison dans tournees
        System.out.print("Maison a supprimer (ex: RueDuParc 3100) : ");
        String cible = sc.nextLine().trim();
        File dossier = new File("data/tournee");
        if (!dossier.exists() || !dossier.isDirectory()) {// si dossier existe pas
            System.out.println("dossier des tournees introuvable.");
            return;}
        File[] fichiers = dossier.listFiles((dir, name) -> name.startsWith("tournee_") && name.endsWith(".txt"));
        if (fichiers == null || fichiers.length == 0) {// si aucun fichier tournee existe
            System.out.println("aucun fichier de tournee trouve.");
            return;}
        boolean supprimeAuMoinsUneFois = false;// boolean de suppression
        for (File f : fichiers) {
            try (Scanner fic = new Scanner(f)) {
                StringBuilder contenu = new StringBuilder();
                int ligneNum = 1;
                boolean supprimeDansCeFichier = false;
                while (fic.hasNextLine()) {
                    String ligne = fic.nextLine().trim();
                    if (ligne.equalsIgnoreCase(cible)) { // ligne a supprimer
                        System.out.println(" supprime dans " + f.getName()
                                + " (ligne " + ligneNum + ")");
                        supprimeDansCeFichier = true;
                        supprimeAuMoinsUneFois = true;
                    } else {
                        contenu.append(ligne).append("\n"); // on garde les autres lignes
                    }
                    ligneNum++;}
                if (supprimeDansCeFichier) { // reecriture si suppression
                    try (FileWriter fw = new FileWriter(f)) {
                        fw.write(contenu.toString());
                    }}} catch (Exception e) {
                System.out.println("erreur traitement fichier : " + f.getName());
            }}
        if (!supprimeAuMoinsUneFois) {
            System.out.println(" maison introuvable dans les tournees.");// si elle n'appartient a aucune tournee
        } else {
            System.out.println(" suppression terminee.");//bonne suppression
        }}
    private void rechercherJourCommune() { // determine le jour d une commune via welsh powell
        System.out.print("Nom de la commune  : ");
        String nom = sc.nextLine().trim();
        try {
            Communes communes = new Communes("data/communes"); // lecture fichier communes
            int index = -1;
            for (int i = 0; i < communes.getSecteurs().size(); i++) { // recherche par code lettre
                if (communes.getSecteur(i).getCode().equalsIgnoreCase(nom)) {
                    index = i;
                    break;
                }
            }
            if (index == -1) {
                System.out.println(" commune introuvable dans le fichier.");
                return;
            }
            int[] jours = WelshPowell.colorierSimple(communes.getMatrice()); // lancement algo
            int jour = jours[index];
            System.out.println("\n commune trouvee : " + nom);
            System.out.println(" jour de passage : jour " + jour);
            afficherPlanningWelshPowell(jours, communes); // affichage complet
        } catch (Exception e) {
            System.out.println("erreur lecture fichier : " + e.getMessage());
        }}
    private void afficherPlanningWelshPowell(int[] jours, Communes communes) { // affichage final
        int max = 0;
        for (int j : jours) if (j > max) max = j; // recherche du nombre max de jours
        System.out.println("\n--- planning complet ---");
        for (int j = 1; j <= max; j++) { // parcours des jours
            System.out.print("jour " + j + " : ");
            boolean first = true;
            for (int i = 0; i < jours.length; i++) { // parcours des communes
                if (jours[i] == j) {
                    if (!first) System.out.print(", ");
                    System.out.print(communes.getSecteur(i).getCode());
                    first = false;
                }}
            System.out.println();}}
}

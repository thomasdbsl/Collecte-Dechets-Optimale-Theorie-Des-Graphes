package Scenario;

import graphe.*;
import theme1.*;
import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class scenarioTheme1 extends scenario {

    protected Scanner sc;

    public scenarioTheme1(Scanner sc) {
        this.sc = sc;
    }

    @Override
    public void executer() throws Exception {

        int choix;
        String VERT = "\u001B[32m";
        String RESET = "\u001B[0m";
        String ROUGE = "\u001B[31m";
        String JAUNE = "\u001B[33m";
        String BLEU  = "\u001B[34m";
        String VIOLET= "\u001B[35m";

        do {
            System.out.println("\nTHÈME 1 : Collecte aux pieds des habitations");
            System.out.println(BLEU + "1 - Hypothèse 1 : Calculer un itinéraire (HO1)");
            System.out.println(VIOLET + "2 - Hypothèse 2 : Ensemble des 4 méthodes");
            // --- AJOUT ---
            System.out.println(JAUNE + "3 - Problème 2 : Collecte Complète (Euler)");
            // -------------
            System.out.println(ROUGE + "4 - Retour" + RESET);
            System.out.print("Votre choix : ");

            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:
                    executerHypothese1();
                    break;

                case 2:
                    executerHypothese2();
                    break;

                case 3:
                    // Appel de la nouvelle méthode pour Euler
                    executerProbleme2();
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (true);
    }

    // Hypothèse 1 : Itinéraire simple

    private void executerHypothese1() throws Exception {
        String RESET = "\u001B[0m";
        String ROUGE = "\u001B[31m";
        String BLEU  = "\u001B[34m";

        System.out.println(BLEU + "\n--- hypothèse 1 : itinéraire simple (HO1)" + RESET);

        Reseau reseau = new Reseau();
        reseau.chargerDepuisFichier("data/rues.txt");

        Sommet centre = reseau.getSommet("CentreTri", 12);

        System.out.print("Entrez le nom d'une rue (ex: RueVictorHugo) : ");
        String nom = sc.nextLine();

        System.out.print("Entrez le numero de la maison : ");
        int dist;
        try {
            dist = sc.nextInt();
        } catch (Exception e) {
            System.out.println(ROUGE + "erreur : vous devez entrer un nombre correct." + RESET);
            sc.nextLine(); // vider la mauvaise entrée
            return;        // sortir proprement
        }

        Sommet cible = reseau.getSommet(nom, dist);
        if (cible == null) {
            System.out.println(ROUGE + "adresse introuvable : " + nom + RESET );
            return;
        }
        Itineraire it = Itineraire.Dijkstra(reseau, centre, cible);

        if (it == null)
            System.out.println(ROUGE + "aucun itinéraire trouvé !" + RESET);
        else
            System.out.println(it);
    }

    //hypothèse 2 : 4 choix internes

    private void executerHypothese2() throws Exception {

        int choix;
        String VERT = "\u001B[32m";
        String RESET = "\u001B[0m";
        String ROUGE = "\u001B[31m";
        String JAUNE = "\u001B[33m";
        String BLEU  = "\u001B[34m";
        String VIOLET= "\u001B[35m";
        String BLEU2  = "\u001B[36m";
        String ROSE   = "\u001B[95m";
        String BLEU3  = "\u001B[94m";

        do {
            System.out.println(VIOLET + "\n--- Hypothèse 2 : Choix de l'algorithme ---");
            System.out.println(JAUNE + "1 - Générer les fichiers de tournées (groupes de 10)");
            System.out.println(VERT + "2 - Calculer une tournée complète (HO1)");
            System.out.println(BLEU2 + "3 - Calculer itinéraire orienté (HO2)");
            System.out.println(ROUGE + "4 - Calculer itinéraire mixte (HO3)");
            System.out.println(BLEU + "5 - Calculer tournée orienté (H02)");
            System.out.println(ROSE + "6 - Calculer tournée mixte (HO3)");

            System.out.println(BLEU3 + "7 - Retour" + RESET);
            System.out.print("Votre choix : ");

            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                //OPTION 1 : générer fichiers
                case 1:
                    ListeDemande.genererFichiersTournees(
                            "data/rues.txt",
                            "data/tournee"
                    );
                    break;

                //OPTION 2 : tournée complète HO1
                case 2: {
                    Reseau reseau = new Reseau();
                    reseau.chargerDepuisFichier("data/rues.txt");
                    Sommet centre = reseau.getSommet("CentreTri", 12);

                    System.out.print("nom du fichier tournée (ex: tournee_1.txt) : ");
                    String f = sc.nextLine();

                    String chemin = "data/tournee/" + f;

                    ArrayList<Sommet> liste = ListeDemande.lireTournee(chemin, reseau);

                    if (liste.isEmpty()) {
                        System.out.println(ROUGE + "erreur : tournée vide ou fichier introuvable" + RESET);
                        break;
                    }

                    Itineraire tournee = Itineraire.tournee(reseau, centre, liste);
                    if (tournee == null)
                        System.out.println(ROUGE + "erreur lors du calcul" + RESET);
                    else
                        System.out.println(tournee);

                    // 🔥 Suppression automatique du fichier tournée
                    File fichierTournee = new File(chemin);
                    if (fichierTournee.delete()) {
                        System.out.println("fichier supprimé : " + f);
                    } else {
                        System.out.println(ROUGE+ "impossible de supprimer le fichier : " + f + RESET);
                    }

                    break;
                }

                /* --- OPTION 3 : chemin HO2 orienté --- */
                case 3: {
                    Reseau reseau = new Reseau();
                    reseau.chargerDepuisFichierOriente("data/rues.txt");
                    Sommet centre = reseau.getSommet("CentreTri", 12);
                    System.out.print("entrez le nom d'une rue (ex: RueVictorHugo) : ");
                    String nom = sc.nextLine();

                    System.out.print("entrez le numero de la maison : ");
                    int dist;
                    try {
                        dist = sc.nextInt();
                    } catch (Exception e) {
                        System.out.println(ROUGE + " erreur : vous devez entrer un nombre correct" + RESET);
                        sc.nextLine(); // vider la mauvaise entrée
                        return;        // sortir proprement
                    }

                    Sommet cible = reseau.getSommet(nom, dist);
                    if (cible == null) {
                        System.out.println(ROUGE + "adresse introuvable : " + nom +  RESET);
                        return;
                    }
                    Itineraire it = Itineraire.Dijkstra(reseau, centre, cible);

                    if (it == null) System.out.println(ROUGE + "aucun chemin !" + RESET);
                    else System.out.println(it);
                    break;
                }
                case 4: {
                    Reseau reseau = new Reseau();
                    reseau.chargerDepuisFichierMixte("data/rues.txt");
                    Sommet centre = reseau.getSommet("CentreTri", 12);
                    System.out.print("Entrez le nom d'une rue (ex: RueVictorHugo) : ");
                    String nom = sc.nextLine();

                    System.out.print("Entrez le numero de la maison : ");
                    int dist;
                    try {
                        dist = sc.nextInt();
                    } catch (Exception e) {
                        System.out.println(ROUGE + " erreur : vous devez entrer un nombre correct.");
                        sc.nextLine(); // vider la mauvaise entrée
                        return;        // sortir proprement
                    }

                    Sommet cible = reseau.getSommet(nom, dist);
                    if (cible == null) {
                        System.out.println(" Adresse introuvable : " + nom );
                        return;
                    }
                    Itineraire it = Itineraire.Dijkstra(reseau, centre, cible);

                    if (it == null) System.out.println("Aucun chemin !");
                    else System.out.println(it);
                    break;
                }
                case 5: {
                    Reseau reseau = new Reseau();
                    reseau.chargerDepuisFichierOriente("data/rues.txt");
                    Sommet centre = reseau.getSommet("CentreTri", 12);

                    System.out.print("Nom du fichier tournée (ex: tournee_1.txt) : ");
                    String f = sc.nextLine();

                    String chemin = "data/tournee/" + f;

                    ArrayList<Sommet> liste = ListeDemande.lireTournee(chemin, reseau);

                    if (liste.isEmpty()) {
                        System.out.println("Erreur : tournée vide ou fichier introuvable.");
                        break;
                    }

                    Itineraire tournee = Itineraire.tournee(reseau, centre, liste);
                    if (tournee == null)
                        System.out.println("Erreur lors du calcul");
                    else
                        System.out.println(tournee);

                    File fichierTournee = new File(chemin);
                    if (fichierTournee.delete()) {
                        System.out.println("✓ Fichier supprimé : " + f);
                    } else {
                        System.out.println("⚠ Impossible de supprimer le fichier : " + f);
                    }

                    break;
                }

                case 6: {
                    Reseau reseau = new Reseau();
                    reseau.chargerDepuisFichierMixte("data/rues.txt");
                    Sommet centre = reseau.getSommet("CentreTri", 12);

                    System.out.print("Nom du fichier tournée (ex: tournee_1.txt) : ");
                    String f = sc.nextLine();

                    String chemin = "data/tournee/" + f;

                    ArrayList<Sommet> liste = ListeDemande.lireTournee(chemin, reseau);

                    if (liste.isEmpty()) {
                        System.out.println("Erreur : tournée vide ou fichier introuvable.");
                        break;
                    }

                    Itineraire tournee = Itineraire.tournee(reseau, centre, liste);
                    if (tournee == null)
                        System.out.println("Erreur lors du calcul");
                    else
                        System.out.println(tournee);

                    File fichierTournee = new File(chemin);
                    if (fichierTournee.delete()) {
                        System.out.println("✓ Fichier supprimé : " + f);
                    } else {
                        System.out.println("⚠ Impossible de supprimer le fichier : " + f);
                    }

                    break;
                }

                case 7:
                    return;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (true);
    }

    // PROBLÈME 2 : COLLECTE COMPLÈTE (ALGO EULERIEN)
    private void executerProbleme2() throws Exception {
        String VERT = "\u001B[32m";
        String RESET = "\u001B[0m";
        String ROUGE = "\u001B[31m";
        String JAUNE = "\u001B[33m";
        String BLEU  = "\u001B[34m";
        String VIOLET= "\u001B[35m";
        String ROSE   = "\u001B[95m";

        System.out.println(JAUNE + "\nProblème 2 : Collecte Complète (Euler)");
        System.out.println(BLEU + "1 - HO1 : Non Orienté");
        System.out.println(ROUGE + "2 - HO2 : Orienté" + RESET);
        System.out.print("Votre choix : ");
        int hyp = sc.nextInt();
        sc.nextLine();

        System.out.println(VERT + "1 - Cas Pair (Test)");
        System.out.println(VIOLET + "2 - Cas Impair (Test)");
        System.out.println(ROSE + "3 - Cas Général (Avignon)" + RESET);
        System.out.print("Votre choix : ");
        int cas = sc.nextInt();
        sc.nextLine();

        String f = "rues.txt";
        if (hyp == 1 && cas == 1) f = "test_ho1_pair.txt";
        else if (hyp == 1 && cas == 2) f = "test_ho1_2impairs.txt";
        // else f reste "rues.txt" pour Avignon

        Reseau reseau = new Reseau();
        if (hyp == 1)
            reseau.chargerDepuisFichier("data/" + f);
        else
            reseau.chargerDepuisFichierOriente("data/" + f);

        // On prend un sommet de départ
        Sommet depart = null;
        if (!reseau.getSommets().isEmpty()) {
            // Essaie de prendre le CentreTri s'il existe
            depart = reseau.getSommet("CentreTri", 12);
            if (depart == null) {
                // Sinon le premier venu
                depart = reseau.getSommets().iterator().next();
            }
        }

        Itineraire res = (hyp == 1) ? AlgoEulerien.resoudreHO1(reseau, depart)
                : AlgoEulerien.resoudreHO2(reseau, depart);

        if (res != null) {
            System.out.println("tournée Complète OK (" + res.aretes.size() + " rues).");
            // On limite l'affichage si c'est trop long (Avignon)
            if (res.aretes.size() < 100)
                System.out.println(res);
        } else {
            System.out.println(ROUGE + "erreur : graphe non connexe ou impossible.");
        }
    }
}

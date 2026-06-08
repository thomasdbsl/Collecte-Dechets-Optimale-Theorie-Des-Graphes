package Scenario;

import theme3.Communes;
import theme3.Secteurs;
import theme3.WelshPowell;

import java.util.Scanner;

public class ScenarioTheme3 {

    private Scanner sc;

    public ScenarioTheme3(Scanner sc) {
        this.sc = sc;
    }

    public void executer() {
        // definition des couleurs pour l affichage console
        String VERT = "\u001B[32m";
        String RESET = "\u001B[0m";
        String ROUGE = "\u001B[31m";
        String JAUNE = "\u001B[33m";
        String BLEU  = "\u001B[34m";

        try {

            System.out.println(JAUNE + "\ntheme 3 : planification des collectes" + RESET);

            // chargement des donnees du graphe depuis le fichier
            Communes communes = new Communes("data/communes");
            System.out.println("choisissez l'hypothèse à traiter :");
            System.out.println(BLEU + "1 - hypothese 1 : contrainte d'adjacence uniquement (Welsh-Powell classique)");
            System.out.println(VERT + "2 - hypothese 2 : ddjacence + Contrainte de charges" + RESET);
            System.out.print("votre choix : ");

            int choix = sc.nextInt();
            sc.nextLine();

            if (choix == 1) {
                // hypothese 1 execution simple sans poids
                System.out.println(BLEU + "\nhypothese 1 : planning sans contrainte de charges"+ RESET);

                // application de l algorithme welsh powell
                int[] jours = WelshPowell.colorierSimple(communes.getMatrice());
                communes.afficher();
                // affichage du resultat
                afficherResultatsSimple(jours, communes);
                afficherResultatsSimple(jours, communes);

            } else if (choix == 2) {
                // hypothese 2 execution avec gestion de la capacite
                System.out.println(VERT + "\n hypothèse 2 : planning avec contrainte de charges" + RESET);

                // generation aleatoire des poids des dechets pour la simulation
                System.out.println("quantité de déchets : simulation entre 5 et 20 tonnes...");
                communes.genererDechetsAleatoires(5, 20);

                // saisie des parametres de la flotte de camions
                System.out.print("nombre de camions (N) : ");
                int n = sc.nextInt();
                System.out.print("capacité d'un camion (C) : ");
                int c = sc.nextInt();
                sc.nextLine();

                // calcul de la capacite totale disponible par jour
                int capTotale = n * c;
                System.out.println("-> capacité journalière de la flotte : " + capTotale + " tonnes");

                // appel de l algorithme avec la contrainte de poids
                int[] jours = WelshPowell.colorierContrainte(
                        communes.getMatrice(),
                        communes.getSecteurs(),
                        capTotale
                );

                // affichage detaille avec les poids
                afficherResultatsComplet(jours, communes, capTotale);

            } else {
                System.out.println(ROUGE + "choix invalide");
            }

        } catch (java.io.FileNotFoundException e) {
            // gestion erreur si le fichier n est pas trouve
            System.out.println(ROUGE + "communes.txt est introuvable" + RESET);
        } catch (Exception e) {
            System.out.println(ROUGE + "erreur theme 3 : " + e.getMessage() + RESET);
            e.printStackTrace();
        }
    }


    private void afficherResultatsSimple(int[] jours, Communes communes) {
        // calcul du nombre de jours total
        int max = 0;
        for(int j : jours) if(j > max) max = j;

        System.out.println("\nrésultat H1 (nb jours minimum : " + max + ")");
        // boucle d affichage pour chaque jour
        for(int j=1; j<=max; j++) {
            System.out.print("JOUR " + j + " : ");
            boolean first = true;
            for(int i=0; i<jours.length; i++) {
                if(jours[i] == j) {
                    if(!first) System.out.print(", ");
                    System.out.print(communes.getSecteur(i).getCode());
                    first = false;
                }
            }
            System.out.println();
        }
    }

    private void afficherResultatsComplet(int[] jours, Communes communes, int capMax) {
        String ROUGE = "\u001B[31m";

        int max = 0;
        for(int j : jours) if(j > max) max = j;

        System.out.println("\nresultat H2 (nb jours nécessaires : " + max + ")");
        // affichage jour par jour avec calcul des totaux
        for (int j = 1; j <= max; j++) {
            System.out.println(">>> JOUR " + j);
            int total = 0;
            for (int i = 0; i < jours.length; i++) {
                if (jours[i] == j) {
                    Secteurs s = communes.getSecteur(i);
                    System.out.println("   - " + s.getCode() + " : " + s.getQuantiteDechets() + " t");
                    total += s.getQuantiteDechets();
                }
            }
            System.out.println("   total déchets : " + total + " / " + capMax);
            // alerte visuelle en cas de depassement de capacite
            if(total > capMax) System.out.println(ROUGE + "   /!\\ attention surcharge /!\\");
        }
    }
}
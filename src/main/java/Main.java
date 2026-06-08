import Scenario.*;
import UtilisateurP.MenuUtilisateur;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choix;

        do {

            String VERT = "\u001B[32m";
            String RESET = "\u001B[0m";
            String ROUGE = "\u001B[31m";
            String JAUNE = "\u001B[33m";
            String BLEU  = "\u001B[34m";
            String VIOLET= "\u001B[35m";
            String BLEU2  = "\u001B[36m";

            // On met VERT au début
            System.out.println(VERT + "      ________________   ___/-\\___     ___/-\\___     ___/-\\___");
            System.out.println("     / /             ||  |---------|   |---------|   |---------|");
            System.out.println("    / /              ||   |       |     | | | | |     |   |   |");
            System.out.println("   / /             __||   |       |     | | | | |     | | | | |");
            System.out.println("  / /   \\\\          I||   |       |     | | | | |     | | | | |");
            System.out.println(" (-------------------||   | | | | |     | | | | |     | | | | |");
            System.out.println(" ||               == ||   |_______|     |_______|     |_______|");
            System.out.println(" ||                  | =============================================");
            System.out.println(" ||          ____    |                                ____      |");
            System.out.println("( | o      / ____ \\                                 / ____ \\    |)");
            System.out.println(" ||      / / . . \\ \\                              / / . . \\ \\   |");
            System.out.println("[ |_____| | .   . | |____________________________| | .   . | |__]");
            System.out.println("          | .   . |                                | .   . |");
            // On met RESET à la fin pour que le reste du menu ne soit pas vert
            System.out.println("           \\_____/                                  \\_____/" + RESET);
            System.out.println();

            System.out.println("=======================================================");
            System.out.println("                      MENU PRINCIPAL");
            System.out.println("========================================================");
            System.out.println(ROUGE + "1 - thème 1 : Itinéraires (Dijkstra / Tournées)");
            System.out.println(BLEU + "2 - thème 2 : Optimisation (MST / Plus Proche Voisin)");
            System.out.println(JAUNE + "3 - thème 3 : Planification (Secteurs / Coloration)");
            System.out.println(VIOLET + "4 - Utilisateur");
            System.out.println(BLEU2 + "5 - Quitter" + RESET);
            System.out.print("Votre choix : ");

            if (sc.hasNextInt()) {
                choix = sc.nextInt();
                sc.nextLine();
            } else {
                sc.nextLine();
                choix = -1;
            }

            try {
                switch (choix) {

                    case 1:
                        new scenarioTheme1(sc).executer();
                        break;

                    case 2:
                        // Appelle directement la classe qui regroupe MST + PPV
                        new scenarioTheme2(sc).executer();
                        break;

                    case 3:
                        new ScenarioTheme3(sc).executer();
                        break;

                    case 4:
                        new MenuUtilisateur(sc ).afficherMenu();
                        break;

                    case 5:
                        System.out.println("Fermeture...");
                        break;

                    default:
                        System.out.println(ROUGE + "choix invalide, veuillez saisir un numéro entre 1 et 5");
                }

            } catch (Exception e) {
                System.out.println(ROUGE + "erreur générale : " + e.getMessage());
                e.printStackTrace();
            }

        } while (choix != 5);

        sc.close();
    }
}

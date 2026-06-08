package Scenario;
import theme2.*;

import java.util.*;

public class scenarioTheme2 extends scenario {

    private Scanner sc;

    public scenarioTheme2(Scanner sc) {
        this.sc = sc;
    }

    @Override
    public void executer() throws Exception {

        System.out.println("\n=== Thème 2 : Optimisation des points de collecte ===\n");
        System.out.println("1 - Plus Proche Voisin (PPV)");
        System.out.println("2 - MST (Arbre couvrant minimum)");
        System.out.print("Votre choix : ");

        int choix = sc.nextInt();
        sc.nextLine();

        switch (choix) {

            case 1:
                new PPV(reseau, sc).executerPPV();
                break;

            case 2:
                new MST(reseau, sc).executerMST();
                break;

            default:
                System.out.println("Choix invalide.");
        }
    }
}

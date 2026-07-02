package fr.diginamic.automates;

import java.io.IOException;
import java.util.Scanner;

public class JeuDeLaVie {

    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);
        int choix = 0;

        while (choix != 9) {

            System.out.println("Choisissez une configuration :");
            System.out.println("1 - Clignotant");
            System.out.println("2 - Planeur");
            System.out.println("3 - Exemple");
            System.out.println("4 - Balise");
            System.out.println("5 - Bloc");
            System.out.println("6 - Crapaud");
            System.out.println("7 - Ruche");
            System.out.println("8 - Explorateur");
            System.out.println("9 - Quitter");

            choix = scanner.nextInt();

            String chemin;

            switch (choix) {

                case 1:
                    chemin = "configurations/clignotant.txt";
                    break;

                case 2:
                    chemin = "configurations/planeur.txt";
                    break;

                case 3:
                    chemin = "configurations/exemple.txt";
                    break;

                case 4:
                    chemin = "configurations/balise.txt";
                    break;

                case 5:
                    chemin = "configurations/bloc.txt";
                    break;

                case 6:
                    chemin = "configurations/crapaud.txt";
                    break;

                case 7:
                    chemin = "configurations/ruche.txt";
                    break;

                case 8:
                    chemin = "configurations/explorateur.txt";
                    break;

                case 9:
                    System.out.println("Vous quittez le jeu");
                    continue;

                default:
                    System.out.println("Choix invalide");
                    continue;
            }

            Grille grille = LecteurConfiguration.lire(chemin);

            for (int generation = 1; generation <= 100; generation++) {

                nettoyerConsole();

//                System.out.println("Génération " + generation);
                grille.afficher();

                grille.genererGenerationSuivante();

                try {
                    Thread.sleep(90);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }

        scanner.close();
    }


    private static void nettoyerConsole() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

}

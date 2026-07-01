package fr.diginamic.automates;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class LecteurConfiguration {

    public static Grille lire(String chemin) throws IOException {

        List<String> lignes = Files.readAllLines(Path.of(chemin));


        int nombreLignes = lignes.size();
        int nombreColonnes = 0;

        for (String ligne : lignes) {
            if (ligne.length() > nombreColonnes) {
                nombreColonnes = ligne.length();
            }
        }

        Grille grille = new Grille(nombreLignes, nombreColonnes);

        for (int ligne = 0; ligne < lignes.size(); ligne++) {

            String contenuLigne = lignes.get(ligne);

            for (int colonne = 0; colonne < contenuLigne.length(); colonne++) {

                char caractere = contenuLigne.charAt(colonne);

                if (caractere == 'X') {
                    grille.ajouterCellule(ligne, colonne);
                }
            }
        }

        return grille;
    }
}

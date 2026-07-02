package fr.diginamic.automates;

public class Grille {

    private boolean[][] grille;

    public Grille(int nombreLignes, int nombreColonnes) {
        this.grille = new boolean[nombreLignes][nombreColonnes];
    }


    public void ajouterCellule(int ligne, int colonne) {
        grille[ligne][colonne] = true;
    }

    public void afficher() {

        for (boolean[] ligne : this.grille) {

            for (boolean cellule : ligne) {

                if (cellule) {
                    System.out.print("X");
                } else {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }

    private boolean estDansGrille(int ligne, int colonne) {

        return ligne >= 0
                && ligne < grille.length
                && colonne >= 0
                && colonne < grille[0].length;
    }

    public int compterVoisins(int ligne, int colonne) {
        int voisins = 0;

        for (int decalageLigne = -1; decalageLigne <= 1; decalageLigne++){
            for (int decalageColonne = -1; decalageColonne <= 1; decalageColonne++) {

                if (decalageLigne == 0 && decalageColonne == 0) {
                    continue;
                }

                int ligneVoisine = ligne + decalageLigne;
                int colonneVoisine = colonne + decalageColonne;

                if (estDansGrille(ligneVoisine, colonneVoisine)
                        && grille[ligneVoisine][colonneVoisine]) {

                    voisins++;
                }

            }
        }

        return voisins;
    }

    private boolean seraVivante(int ligne, int colonne) {

        int voisins = compterVoisins(ligne, colonne);
        boolean estVivante = grille[ligne][colonne];

        if (estVivante) {
            return voisins == 2 || voisins == 3;
        }

        return voisins == 3;

    }

    private boolean celluleVivanteSurUnBord() {

        int derniereLigne = grille.length - 1;
        int derniereColonne = grille[0].length - 1;

        for (int colonne = 0; colonne < grille[0].length; colonne++) {

            if (grille[0][colonne] || grille[derniereLigne][colonne]) {
                return true;
            }
        }

        for (int ligne = 0; ligne < grille.length; ligne++) {

            if (grille[ligne][0] || grille[ligne][derniereColonne]) {
                return true;
            }
        }

        return false;
    }

    private void agrandirGrille() {

        boolean[][] nouvelleGrille =
                new boolean[grille.length + 2][grille[0].length + 2];

        for (int ligne = 0; ligne < grille.length; ligne++) {

            for (int colonne = 0; colonne < grille[ligne].length; colonne++) {

                nouvelleGrille[ligne + 1][colonne + 1] = grille[ligne][colonne];
            }
        }

        this.grille = nouvelleGrille;
    }

    public void genererGenerationSuivante() {

        if (celluleVivanteSurUnBord()) {
            agrandirGrille();
        }

        boolean[][] nouvelleGrille =
                new boolean[grille.length][grille[0].length];

        for (int ligne = 0; ligne < grille.length; ligne++) {

            for (int colonne = 0; colonne < grille[ligne].length; colonne++) {

                nouvelleGrille[ligne][colonne] =
                        seraVivante(ligne, colonne);
            }
        }

        this.grille = nouvelleGrille;
    }


}

package nombremystere;

import java.util.Random;
import java.util.Scanner;

/**
 * Jeu du nombre mystere - version finale (Etape 5).
 * Trois niveaux de difficulte, nombre d'essais limite et controle des saisies.
 *
 * @author Thibaud Elsen
 */
public class NombreMystere {

    // Parametres des niveaux : indice 0 = facile, 1 = moyen, 2 = difficile
    static final int[] MAXI = {50, 100, 500};
    static final int[] ESSAIS_MAX = {8, 10, 12};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random alea = new Random();

        System.out.println("=== Jeu du nombre mystere ===");
        System.out.println("1 = facile (1-50, 8 essais)");
        System.out.println("2 = moyen (1-100, 10 essais)");
        System.out.println("3 = difficile (1-500, 12 essais)");
        int niveau = lireEntier(sc, "Choisissez un niveau : ", 1, 3);

        int maxi = MAXI[niveau - 1];
        int essaisMax = ESSAIS_MAX[niveau - 1];
        int secret = alea.nextInt(maxi) + 1; // entier entre 1 et maxi

        jouerPartie(sc, secret, maxi, essaisMax);
    }

    /**
     * Deroule une partie et renvoie le nombre d'essais utilises (ou -1 si perdu).
     */
    public static int jouerPartie(Scanner sc, int secret, int maxi, int essaisMax) {
        int nbEssais = 0;

        while (nbEssais < essaisMax) {
            int essai = lireEntier(sc, "Proposez un nombre entre 1 et " + maxi + " : ", 1, maxi);
            nbEssais++;

            if (essai == secret) {
                System.out.println("Bravo ! Trouve en " + nbEssais + " essai(s).");
                return nbEssais;
            }
            String indice = (essai < secret) ? "C'est plus !" : "C'est moins !";
            System.out.println(indice + " Essais restants : " + (essaisMax - nbEssais));
        }
        System.out.println("Perdu ! Le nombre mystere etait " + secret);
        return -1;
    }

    /**
     * Lit un entier compris entre min et max, en redemandant tant que la saisie est invalide.
     * Une saisie invalide (texte, decimal, hors bornes) ne compte pas comme un essai.
     */
    public static int lireEntier(Scanner sc, String question, int min, int max) {
        while (true) {
            System.out.print(question);
            if (sc.hasNextInt()) {
                int valeur = sc.nextInt();
                if (valeur >= min && valeur <= max) {
                    return valeur;
                }
            } else {
                sc.next(); // on jette la saisie qui n'est pas un entier
            }
            System.out.println("Saisie invalide : entier entre " + min + " et " + max + " attendu (essai non compte).");
        }
    }
}

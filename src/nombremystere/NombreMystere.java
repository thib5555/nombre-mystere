package nombremystere;

import java.util.Random;
import java.util.Scanner;

/**
 * Jeu du nombre mystere - Etape 4.
 * Controle des saisies : un texte, un decimal ou un nombre hors de [1 ; 100]
 * est refuse et ne compte pas comme un essai.
 *
 * @author Thibaud Elsen
 */
public class NombreMystere {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random alea = new Random();

        System.out.println("=== Jeu du nombre mystere ===");
        int secret = alea.nextInt(100) + 1;
        int essai = 0;
        int nbEssais = 0;

        while (essai != secret) {
            essai = lireEntier(sc, "Proposez un nombre entre 1 et 100 : ", 1, 100);
            nbEssais++;

            if (essai < secret) {
                System.out.println("C'est plus !");
            } else if (essai > secret) {
                System.out.println("C'est moins !");
            }
        }
        System.out.println("Bravo ! Trouve en " + nbEssais + " essai(s).");
    }

    /**
     * Lit un entier compris entre min et max, en redemandant tant que la saisie est invalide.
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

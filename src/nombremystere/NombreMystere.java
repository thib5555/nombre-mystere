package nombremystere;

import java.util.Random;
import java.util.Scanner;

/**
 * Jeu du nombre mystere - Etape 3.
 * Ajout d'un compteur d'essais affiche en fin de partie.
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
            System.out.print("Proposez un nombre entre 1 et 100 : ");
            essai = sc.nextInt();
            nbEssais++;

            if (essai < secret) {
                System.out.println("C'est plus !");
            } else if (essai > secret) {
                System.out.println("C'est moins !");
            }
        }
        System.out.println("Bravo ! Trouve en " + nbEssais + " essai(s).");
    }
}

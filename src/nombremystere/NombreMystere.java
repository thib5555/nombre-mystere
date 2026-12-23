package nombremystere;

import java.util.Random;
import java.util.Scanner;

/**
 * Jeu du nombre mystere - Etape 1.
 * L'ordinateur tire un nombre entre 1 et 100, le joueur a une seule proposition.
 *
 * @author Thibaud Elsen
 */
public class NombreMystere {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random alea = new Random();

        System.out.println("=== Jeu du nombre mystere ===");
        int secret = alea.nextInt(100) + 1; // entier entre 1 et 100

        System.out.print("Proposez un nombre entre 1 et 100 : ");
        int essai = sc.nextInt();

        if (essai == secret) {
            System.out.println("Bravo, vous avez trouve !");
        } else {
            System.out.println("Rate ! Le nombre etait " + secret);
        }
    }
}

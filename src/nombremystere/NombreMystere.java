package nombremystere;

import java.util.Random;
import java.util.Scanner;

/**
 * Jeu du nombre mystere - Etape 2.
 * Boucle de jeu : le joueur propose jusqu'a trouver, avec les indices plus / moins.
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

        while (essai != secret) {
            System.out.print("Proposez un nombre entre 1 et 100 : ");
            essai = sc.nextInt();

            if (essai < secret) {
                System.out.println("C'est plus !");
            } else if (essai > secret) {
                System.out.println("C'est moins !");
            }
        }
        System.out.println("Bravo, vous avez trouve !");
    }
}

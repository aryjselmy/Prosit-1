import java.util.Scanner;

public class ZooManagement {
    public static void main(String[] args) {

        int nbrCages = 20;
        String zooName = "my zoo";

        System.out.println("Bienvenue au " + zooName +
                " qui contient " + nbrCages + " cages.");

        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez le nom du zoo : ");
        zooName = sc.nextLine();
        while (zooName.trim().isEmpty()) {
            System.out.print("Nom invalide ! Réessayez : ");
            zooName = sc.nextLine();
        }

        System.out.print("Entrez le nombre de cages : ");
        while (!sc.hasNextInt()) {
            System.out.print("Entrez un entier positif : ");
            sc.next();
        }
        nbrCages = sc.nextInt();
        while (nbrCages <= 0) {
            System.out.print("Entrez un entier positif : ");
            nbrCages = sc.nextInt();
        }

        sc.close();

        System.out.println("Votre zoo s'appelle maintenant : " + zooName +
                " et possède " + nbrCages + " cages.");
    }
}

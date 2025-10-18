import java.util.Scanner;

public class ZooManagement {
    int nbrCages = 20;
    String zooName = "my zoo";

    public static void main(String[] args) {
        ZooManagement zoo = new ZooManagement();

        // Affichage initial (Instruction 1)
        System.out.println(zoo.zooName + " comporte " + zoo.nbrCages + " cages.");

        // Interaction avec l'utilisateur (Instruction 2)
        Scanner scanner = new Scanner(System.in);

        String inputName;
        do {
            System.out.print("Entrez le nom du zoo : ");
            inputName = scanner.nextLine().trim();
            if (inputName.isEmpty()) {
                System.out.println("Erreur : le nom du zoo ne peut pas être vide.");
            }
        } while (inputName.isEmpty());

        int inputCages = -1;
        while (inputCages <= 0) {
            System.out.print("Entrez le nombre de cages : ");
            if (scanner.hasNextInt()) {
                inputCages = scanner.nextInt();
                if (inputCages <= 0) {
                    System.out.println("Erreur : le nombre de cages doit être positif.");
                }
            } else {
                System.out.println("Erreur : veuillez entrer un nombre entier.");
                scanner.next(); // vider l'entrée invalide
            }
        }

        // Mise à jour des attributs
        zoo.zooName = inputName;
        zoo.nbrCages = inputCages;

        // Affichage final (Instruction 3)
        System.out.println("Le zoo s'appelle " + zoo.zooName + " et contient " + zoo.nbrCages + " cages.");

        scanner.close();
    }
}


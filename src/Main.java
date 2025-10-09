import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //prosit1
//       // ZooManagement zoo = new ZooManagement();
//        // Affichage initial
//        System.out.println(zoo.zooName + " comporte " + zoo.nbrCages + " cages.");
//
//
//        Scanner scanner = new Scanner(System.in);
//
//        // Lecture du nom
//        String inputName;
//        do {
//            System.out.print("Entrez le nom du zoo : ");
//            inputName = scanner.nextLine().trim();
//            if (inputName.isEmpty()) {
//                System.out.println("Erreur : le nom du zoo ne peut pas être vide.");
//            }
//        } while (inputName.isEmpty());
//
//        // Lecture du nombre
//        int inputCages = -1;
//        do {
//            System.out.print("Entrez le nombre de cages : ");
//            if (scanner.hasNextInt()) {
//                inputCages = scanner.nextInt();
//                if (inputCages <= 0) {
//                    System.out.println("Erreur : le nombre de cages doit être positif.");
//                }
//            } else {
//                System.out.println("Erreur : veuillez entrer un nombre entier.");
//                scanner.next(); // vider l’entrée invalide
//            }
//        } while (inputCages <= 0);
//
//        // Mise à jour
//        zoo.zooName = inputName;
//        zoo.nbrCages = inputCages;
//        // Affichage final
//        System.out.println("Le zoo s'appelle " + zoo.zooName + " et contient " + zoo.nbrCages + " cages.");
//
//        scanner.close();

        //prosit2-q3

//        Animal lion= new Animal("fedelis","simba",9,true);
//        Zoo monZoo = new Zoo("Parc Animalier", "Tunis", 20);
//        Animal lion1= new Animal("blabla","miki",2,false);
//
//
//        System.out.println(lion);
//        System.out.println(monZoo);
//        System.out.println(lion1);
//
//
//        Zoo myZoo = new Zoo("MonZoo", "Tunis", 10);
//        System.out.println("=== Appel de displayZoo() ===");
//        myZoo.displayZoo();


        //prosit3
        Zoo myZoo1 = new Zoo("MonZoo", "Tunis", 3);


        Animal lion2= new Animal("fedelis","polo",2,true);
        Animal tiger = new Animal("fedelis","popo",10
                ,false);
        Animal elephant = new Animal("elephandis","didi",6
                ,false);
        Animal bird = new Animal("moknin","kiki",1
                ,true);

//        //ajout
//        System.out.println("ajout du lion: "+myZoo1.addAnimal(lion2));
//        System.out.println("ajout du tiger: "+myZoo1.addAnimal(tiger));
//        System.out.println("ajout du bird: "+myZoo1.addAnimal(bird));
//        System.out.println("ajout de l'elephant:  "+myZoo1.addAnimal(elephant));

//appel ajout
        System.out.println("----test ajout----");

        myZoo1.addAnimal(tiger);
        myZoo1.addAnimal(lion2);
        myZoo1.addAnimal(bird);
//appel affichage
        myZoo1.afficheAnimals();
//recherche
        System.out.println("----test recherche----");
        int value= myZoo1.searchAniman("simba");
        System.out.println("indice de 'simba'"+value);

        Animal lion3= new Animal("fedelis","polo",2,true);
        int value1= myZoo1.searchAniman("simba");
        System.out.println("indice de 'simba'"+value1);




    }
}
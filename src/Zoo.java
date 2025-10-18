public class Zoo {
    private Animal[] animals;
    private String name;
    private String city;
    private int nbrCages;
    private int animalCount;


    public Zoo(String name, String city, int nbrCages) {
        this.name = name;
        this.city = city;
        this.nbrCages = nbrCages;
        this.animals = new Animal[nbrCages];
        this.animalCount = 0;
    }

    public void displayZoo(){
        System.out.println("zoo: "+name);
        System.out.println("cities: "+city);
        System.out.println("nbrCages: "+nbrCages);
    }

    @Override
    public String toString(){
        return "Zoo{" +
                "name='" + name + '\'' +
                ", city=" + city +
                ", nbrCages=" + nbrCages +
                '}';
    }
//prosit3
    //ajout animal
    public boolean addAnimal(Animal a) {
        if (animalCount >= nbrCages) {
            return false;
        }

        animals[animalCount] = a;
        animalCount++;
        return true;

    }
    //affichage tab
    public void afficheAnimals(){
        for (int i = 0; i < animalCount; i++) {
            System.out.println(animals[i]);
        }
    }
   //recherche dans tab
    public int searchAniman(String name) {
        if (name == null || name.isEmpty()) {
            return -1; // nom vide → pas de recherche
        }

        for (int i = 0; i < animalCount; i++) {
            if (animals[i].getName().equalsIgnoreCase(name)) {
                return i; // trouvé →  retourne l'indice
            }
        }

        return -1; // non trouvé
    }

//suppression de tab
   public boolean removeAnimal(Animal animal){
       if (animal == null || animalCount == 0) {
           return false;
       }

       int indexToRemove = -1;
       for (int i = 0; i < animalCount; i++) {
           if (animals[i] == animal) { // match by reference
               indexToRemove = i;
               break;
           }
       }

       if (indexToRemove == -1) {
           return false;
       }

       for (int i = indexToRemove; i < animalCount - 1; i++) {
           animals[i] = animals[i + 1];
       }
       animals[animalCount - 1] = null;
       animalCount--;
       return true;
   }




}

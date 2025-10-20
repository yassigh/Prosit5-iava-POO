package tn.esprit.gestionzoo.main;
import tn.esprit.gestionzoo.entities.*;

public class PrincipaleZoo {
    public static void main(String[] args) {
        Animal lion = new Animal("A1", "Lion", 5, true);
        Animal chat = new Animal("A1", "chat", 5, true);
        Animal chien = new Animal("A1", "Lion", 5, true);
        Zoo zoo1 = new Zoo("Friguia", "Tunis");
        Zoo zoo2 = new Zoo("SafariLand", "Sousse");
        Zoo z1 = new Zoo("New York ", "New York");
        Zoo z2 = new Zoo("Tokyo ", "Tokyo");
        Zoo z3 = new Zoo("London ", "London");
        Aquatic aquatic = new Dolphin("Poissons", "Sardine", 1, false, "Mer", 5.0f);

        Terrestrial terrestrial = new Terrestrial("Félins", "Tigre", 4, true, 4);
        Dolphin dolphin = new Dolphin("Cétacés", "Flipper", 7, true, "Océan", 25.5f);
        Penguin penguin = new Penguin("Oiseaux", "Pingu", 3, false, "Banquise", 50.0f);
        Terrestrial lions = new Terrestrial("Félin", "Simba", 8, true, 4);
        Dolphin poisson = new Dolphin("Poisson", "Nemo", 2, false, "Océan",15.5f);
        Dolphin dauphinBleu = new Dolphin("Cétacé", "Flipper", 5, true, "Océan Atlantique", 25.5f);
        Penguin empereur = new Penguin("Oiseau", "Pingouin Empereur", 7, false, "Antarctique", 200.0f);


        System.out.println("Instances créées avec succès :");
        System.out.println(aquatic);
        System.out.println(terrestrial);
        System.out.println(dolphin);
        System.out.println(penguin);

        aquatic.swim();   
        dolphin.swim();
        penguin.swim();

        z1.addAquaticAnimal(poisson);
        z1.addAquaticAnimal(dauphinBleu);
        z1.addAquaticAnimal(empereur);
        Aquatic[] aquaticAnimals =z1.getAquaticAnimals();
        for (int i=0;i<z1.getNbrAquaticAnimals();i++) {
            aquaticAnimals[i].swim();
        }
       // System.out.println("zoo: " + myZoo.name + " situe a " + myZoo.city);
       // System.out.println("zoo2: " + zoo1.name );
       // System.out.println("nnombre de cages: " + myZoo.nbrCages);
        //myZoo.displayZoo();

       // System.out.println(myZoo);

       // System.out.println(myZoo.toString());
        zoo1.addAnimal(lion);
        zoo1.addAnimal(chat);

        zoo2.addAnimal(chien);

        zoo1.removeAnimal(chat);

        zoo1.afficherAnimals();
        zoo2.afficherAnimals();

        Zoo plusGrand = Zoo.comparerZoo(zoo1, zoo2);
        if (plusGrand != null) {
            System.out.println("Le zoo avec le plus d'animaux est : " + plusGrand);
        }

}
}

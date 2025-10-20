package tn.esprit.gestionzoo.entities;
public class Zoo {
    private Animal[] animals;
    private Aquatic[] aquaticAnimals = new Aquatic[10];
    private String name;
    private String city;
    private final int NBR_CAGES = 25;
    private int compteur;
    private int nbrAquaticAnimals;


    public Aquatic[] getAquaticAnimals() {
        return aquaticAnimals;
    }
    public int getNbrAquaticAnimals() {
        return nbrAquaticAnimals;
    }
    public void setAquaticAnimals(Aquatic[] aquaticAnimals) {
        this.aquaticAnimals = aquaticAnimals;
    }

    public Zoo(String name) {
        setName(name);
        this.city = "Inconnue";
        this.animals = new Animal[NBR_CAGES];
        this.compteur = 0;
    }

    public Zoo(String name, String city) {
        setName(name);
        this.city = city;
        this.animals = new Animal[NBR_CAGES];
        this.compteur = 0;
    }

    public void displayZoo() {
        System.out.println("Zoo: " + name);
        System.out.println("Ville: " + city);
        System.out.println("Nombre de cages: " + NBR_CAGES);
    }

    @Override
    public String toString() {
        return "Zoo{" + "name='" + name + "', city='" + city + "', animaux=" + compteur + '/' + NBR_CAGES + '}';
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Erreur : le nom du zoo ne doit pas être vide !");
            this.name = "Zoo_Inconnu";
        } else {
            this.name = name;
        }
    }


    public boolean addAnimal(Animal animal) {
        if (isZooFull()) {
            System.out.println(" Impossible d'ajouter " + animal.name + " : zoo plein !");
            return false;
        }

        for (int i = 0; i < compteur; i++) {
            if (animals[i].name.equals(animal.name)) {
                System.out.println(" L'animal " + animal.name + " existe déjà !");
                return false;
            }
        }
        //le methode 2
        if(searchAnimal(animal)!=-1) {
            return false;
        }

        animals[compteur] = animal;
        compteur++;
        System.out.println( animal.name + " ajoute avec succes.");
        return true;
    }


    public boolean removeAnimal(Animal animal) {
        int index = searchAnimal(animal);
        if(index==-1){return false;}
        else {
        for (int i = index; i < compteur-1; i++) {

            animals[i] = animals[i + 1];
        }
                animals[compteur - 1] = null;
                compteur--;
                System.out.println( animal.name + " supprimé avec succès.");
                return true;




    }
    }
    public void addAquaticAnimal(Aquatic aquatic) {
        if (nbrAquaticAnimals < aquaticAnimals.length) {
            aquaticAnimals[nbrAquaticAnimals] = aquatic;
            System.out.println("aquatic animal add successful ");
            nbrAquaticAnimals++;
        } else {
            System.out.println("you can't add more aquatic animals");
        }
    }
    public void afficherAnimals() {
        if (compteur == 0) {
            System.out.println("Le zoo est vide !");
        } else {
            System.out.println("Animaux dans le zoo " + name + " :");
            for (int i = 0; i < compteur; i++) {
                System.out.println("- " + animals[i]);
            }
        }
    }


    public int searchAnimal(Animal animal) {
        for (int i = 0; i < compteur; i++) {
            if (animals[i].name.equals(animal.name)) {
                System.out.println("l'indice de l'animal"+i);
                return i;
            }
        }
        return -1;
    }


    public boolean isZooFull() {
        return compteur >= NBR_CAGES;
    }

    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        if (z1.compteur > z2.compteur) {
            return z1;
        } else if (z2.compteur > z1.compteur) {
            return z2;
        } else {
            System.out.println("⚖Les deux zoos ont le même nombre d'animaux.");
            return null;
        }

    }


    public float maxPenguinSwimmingDepth(){
        float maxPenguinSwimmingDepth = 0;
        for(int i=0; i<nbrAquaticAnimals; i++){
            if(aquaticAnimals[i] instanceof Penguin){
                if (((Penguin) aquaticAnimals[i]).getSwimmingDepth() > maxPenguinSwimmingDepth) {
                    maxPenguinSwimmingDepth=((Penguin) aquaticAnimals[i]).getSwimmingDepth();
                }

            }
        }
        return maxPenguinSwimmingDepth;
    }

    public void displayNumberOfAquaticsByType() {
        int nbrDolphins = 0;
        int nbrPenguins = 0;
        for (int i = 0; i < nbrAquaticAnimals; i++) {
            if (aquaticAnimals[i] instanceof Penguin) {
                nbrPenguins++;
            }
            else {
                nbrDolphins++;
            }
        }
        System.out.println("Nombre dolphins: " + nbrDolphins+"\n Nombre penguins: " + nbrPenguins);
    }
}

package tn.esprit.gestionzoo.entities;
public class Animal {
    String family;
    String name;
    int age;
    boolean isMammal;

     public Animal(String family){
        this.family = family;
    }

    public Animal(String family, String name, int age, boolean isMammal) {
        this.family = family;
        this.name = name;
        setAge(age);
        this.isMammal = isMammal;
    }
    @Override
    public String toString() {
         return "Animal{" + "family='" + family  + ", name='" + name + ", age=" + age + ", isMammal=" + isMammal + '}';
    }


    public void setAge(int age) {
        if (age < 0) {
            System.out.println("Erreur : l'âge d'un animal ne peut pas être négatif !");
            this.age = 0;
        } else {
            this.age = age;
        }
    }
}

package app;
import model.*;

public class Application {


    public static void main(String[] args) {
        Zoo zoo = new Zoo("Uqmari", "7777", " Via Pueblotapao");
        Dog dog = new Dog("0001", "Pedro", "Perro", "Bulterrier");
        Cat cat = new Cat("0002", "Rodri", "Gato", "Blanco");
        Cow cow = new Cow("0003", "Lola", "Vaca", "1200 kg");
        Monkey monkey = new Monkey("0004", "Miguel", "Mono", "178 cm");
        Tiger tiger = new Tiger("0005", "Victor", "Tigre", "Rib eye");

        zoo.createAnimal(dog);
        zoo.createAnimal(cat);
        zoo.createAnimal(cow);
        zoo.createAnimal(monkey);
        zoo.createAnimal(tiger);

        System.out.println(zoo.makeSounds()+"\n"+zoo.toString());
    }

}
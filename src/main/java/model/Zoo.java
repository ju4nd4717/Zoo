package model;

import java.util.ArrayList;

public class Zoo {
    private String name;
    private String nit;
    private String direction;
    private ArrayList<Animal> animalList;


    public Zoo(String name, String nit, String direction) {
        this.name = name;
        this.nit = nit;
        this.direction = direction;
        this.animalList = new ArrayList<>();
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setNit(String nit){
        this.nit = nit;
    }
    public String getNit(){
        return nit;
    }
    public void setDirection(String direction){
        this.direction = direction;
    }
    public String getDirection(){
        return direction;
    }
    public void setAnimalList(ArrayList<Animal> animalList){
        this.animalList = animalList;
    }
    public ArrayList <Animal> getAnimalList(){
        return animalList;
    }

    @Override
    public String   toString() {
        String result ="Zoo: "+name+" NIT: "+nit+" Direccion: "+direction+" Animales: ";
        for(Animal a : animalList){
            result += a.getType()+ ", ";
        }
        return result;
    }

    public String createAnimal(Animal animal){
        String message = "The animal has been created";
        if(readAnimal(animal) == null){
            animalList.add(animal);
        }

        return message;
    }

    public Animal readAnimal(Animal animal){
        Animal result = null;
        for(Animal animal1 : animalList){
            if(animal1 == animal){
                result = animal;
            }
        }
        return result;
    }

    public String updateAnimal(Animal animal, Animal animal1){
        String message = "The animal does not exist";
        if(readAnimal(animal) != null){
            animalList.remove(animal);
            animalList.add(animal1);
            message = "The animal has been uploaded";
        }
        return message;
    }

    public String deleteAnimal(Animal animal){
        String message = "The animal does not exist ";
        if(readAnimal(animal)!= null){
            animalList.remove(animal);
            message = "The animal has been deleted";
        }
        return message;
    }

    public String makeSounds(){
        String sound = " ";
        for(Animal a : animalList){
            sound += a.makeSound()+"\n";
        }
        return sound;
    }


}


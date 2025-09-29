package model;

public class Dog extends Animal {
    private String race;

    public Dog(String code, String name, String type, String race ){
        super(code, name, type);
        this.race = race;
    }

    public String getRace() {
        return race;
    }

    public void setRace(String race) {
        this.race = race;
    }

    public String makeSound(){
        return "Hola beibi";
    }



}

package model;

public class Cow extends Animal {
    private String weight;

    public Cow(String code, String name, String type, String weight ){
        super(code, name, type);
        this.weight = weight;
    }

    public String getWeight() {
        return weight;
    }

    public void setWeight(String weight) {
        this.weight = weight;
    }

    public String makeSound(){
        return "Muuu";
    }
}

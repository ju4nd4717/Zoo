package model;

public class Cat extends Animal {
    private String color;

    public Cat(String code, String name, String type, String color ){
        super(code, name, type);
        this.color = color;
    }

    public String getColor(){
        return color;
    }
    public void setColor(String color){
        this.color = color;
    }

    public String makeSound(){
        return "Miau";
    }
}

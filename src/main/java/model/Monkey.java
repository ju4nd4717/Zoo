package model;

public class Monkey extends Animal{
    private String hight;

    public Monkey(String code, String name, String type, String hight ) {
        super(code, name, type);
        this.hight = hight;
    }

    public String getHight() {
        return hight;
    }

    public void setHight(String hight) {
        this.hight = hight;
    }

    public String makeSound(){
        return "Uaua";
    }
}



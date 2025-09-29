package model;

public class Tiger extends Animal{
    private String food;

    public Tiger(String code, String name, String type, String food ){
        super(code, name, type);
        this.food = food;
    }
    public String getFood(){
        return food;
    }

    public void setFood(String food){
        this.food = food;
    }

    public String makeSound(){
        return "Grr";
    }
}

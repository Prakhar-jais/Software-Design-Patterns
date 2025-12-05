package StructuralPattern.Decorator;

public class basic_Pizza extends Pizza{

    public  void basicDescription(){
        System.out.println("Basic pizza :");
    }

    @Override
    public String specialisedDescription() {
        return "Basic pizza : Simple Wheat based Pizza Base and general toppings ";
    }

    @Override
    public int getPrice() {
        return 190;
    }
}

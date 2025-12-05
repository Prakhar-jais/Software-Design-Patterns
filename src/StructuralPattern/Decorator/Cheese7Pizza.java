package StructuralPattern.Decorator;

public class Cheese7Pizza extends PizzaDecorator{

    Pizza bpizza;


    @Override
    public String specialisedDescription() {
        return bpizza.specialisedDescription()+"7 different types of cheese layers on the top";
    }

    @Override
    public int getPrice() {
        return bpizza.getPrice()+50;
    }

    Cheese7Pizza(Pizza obj1){
        this.bpizza = obj1;
    }

}

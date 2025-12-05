package StructuralPattern.Decorator;

public class Main {
    public static void main(String[] args) {
        Pizza pizza = new basic_Pizza();
        System.out.println("Description"+pizza.specialisedDescription()+"\n"+"Price :"+pizza.getPrice() +"\n\n");

        Pizza pizzaCheese = new Cheese7Pizza(pizza);
        System.out.println("Description"+pizzaCheese.specialisedDescription()+"\n"+"Price :"+pizzaCheese.getPrice());
    }
}

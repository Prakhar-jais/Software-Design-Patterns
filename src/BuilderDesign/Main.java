package BuilderDesign;

public class Main {
    public static void main(String[] args) {
        User obj = new User.UserBuilder().setName("Parker").setEmail("xyz@gmail.com").setID(12).build();
        System.out.println("My name is : "+obj.getName()+"\n"+"My email is :"+ obj.getEmail()+"\n"+"My Id is :"+obj.getID());
    }
}

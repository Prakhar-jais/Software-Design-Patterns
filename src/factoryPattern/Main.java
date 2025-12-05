package factoryPattern;

public class Main {
    public static void main(String[] args) {

        Employee WebObj = EmployeeFactory.getEmployee("WEB");
        System.out.println(WebObj.designation());
        System.out.println(WebObj.salary());
        Employee AndroidObj = EmployeeFactory.getEmployee("ANDROID");
        System.out.println(AndroidObj.designation());
        System.out.println(AndroidObj.salary());




    }
}

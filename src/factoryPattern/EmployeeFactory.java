package factoryPattern;

public class EmployeeFactory {

    public static Employee getEmployee(String empType){
        if(empType=="ANDROID"){

            return new AndroidDev();
        }
        else if(empType=="WEB"){
            return new WebDeveloper();
        }
        else{
            return null;
        }
    }
}

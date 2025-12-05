package Singleton_Pattern;

import java.sql.SQLOutput;

public class Main {

    public static void main(String[] args) {

//        For Lazy Initialization
        SingletonPat Lobj1 = SingletonPat.getSingletonPatObj();
        SingletonPat Lobj2 = SingletonPat.getSingletonPatObj();

        if(Lobj1.hashCode() == Lobj2.hashCode()){
            System.out.println("They Lazy Init obj are equal");
        }
        else{
            System.out.println("They Lazy Init obj are not equal");
        }

//        For eager Initialization

        SingletonPat_Eager Eobj1 = SingletonPat_Eager.getSingletonPat_Eager();
        SingletonPat_Eager Eobj2 = SingletonPat_Eager.getSingletonPat_Eager();

        if(Eobj1.hashCode() == Eobj2.hashCode()){
            System.out.println("They Eager Init Objects are equal");
        }
        else{
            System.out.println("They Eager Init Objects are not equal");
        }


    }
}

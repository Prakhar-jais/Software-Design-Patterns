package Singleton_Pattern;

public class SingletonPat_Eager {

    private static SingletonPat_Eager obj = new SingletonPat_Eager();

    public static SingletonPat_Eager getSingletonPat_Eager(){
        return obj;
    }
}

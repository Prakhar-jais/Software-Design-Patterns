package Singleton_Pattern;

public class SingletonPat {

    private static SingletonPat obj1 ;
    private SingletonPat(){

    }


    // this is lazy initialization
    public static SingletonPat getSingletonPatObj(){


        synchronized (SingletonPat.class){
            if(obj1==null){
                obj1 = new SingletonPat();

            }
        }

        return obj1;
    }


}

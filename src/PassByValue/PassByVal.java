package PassByValue;
import java.util.*;

public class PassByVal {
    public static void change(ArrayList<Integer>al,int a){
        al.add(1);
        al.add(2);
        al.add(3);
        a+=2;
    }

    public static void main(String[] args) {
        int val = 10;
        ArrayList<Integer>al = new ArrayList<>();
        al.add(5);
        al.add(6);
        System.out.println(al);
        System.out.println(val);

        change(al,val);
        System.out.println(al);
        System.out.println(val);


    }




}

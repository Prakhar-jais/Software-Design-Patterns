package prototypePattern;

import java.util.HashMap;

public class studentRegistry {

    HashMap<String,student> hm = new HashMap<>();

    public void register(String key,student st){
        hm.put(key,st);
    }

    public student getStudent(String key) {
        return hm.get(key);
    }
}

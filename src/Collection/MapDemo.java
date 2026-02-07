package Collection;

import java.util.HashMap;
import java.util.Map;

public class MapDemo {
    public static void main(String ar[]){
        Map<Integer,String> map= new HashMap<>();
        map.put(1,"John");
        map.put(2,"Jane");
        map.put(3,"Doe");

        System.out.println("user with id 2: "+map.get(2));

        //get all users
        for(Map.Entry<Integer,String> entry: map.entrySet()){
            System.out.println(entry.getKey()+":"+entry.getValue());
        }
    }
}

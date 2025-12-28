import java.util.*;
public class UC7_CountByCityState{
    static void run(){
        Map<String,Integer> map=new HashMap<>();
        for(Contact c:UC2_CreateContact.contacts)
            map.put(c.city,map.getOrDefault(c.city,0)+1);
        System.out.println(map);
    }
}

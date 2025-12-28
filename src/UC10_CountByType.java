import java.util.*;
public class UC10_CountByType{
    static void run(){
        Map<String,Long> count=new HashMap<>();
        UC9_AddAddressBookType.typeMap.values().forEach(t->count.put(t,count.getOrDefault(t,0L)+1));
        System.out.println(count);
    }
}

import java.util.*;
public class UC9_AddAddressBookType{
    static Map<String,String> typeMap=new HashMap<>();
    static void run(Scanner sc){
        System.out.println("Enter FirstName and Type");
        typeMap.put(sc.next(),sc.next());
    }
}

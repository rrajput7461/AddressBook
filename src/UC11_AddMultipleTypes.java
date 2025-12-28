import java.util.*;
public class UC11_AddMultipleTypes{
    static void run(Scanner sc){
        System.out.println("Enter FirstName and two Types");
        String name=sc.next();
        String t1=sc.next();
        String t2=sc.next();
        UC9_AddAddressBookType.typeMap.put(name,t1+","+t2);
    }
}

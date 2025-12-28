import java.util.*;
public class UC6_RetrieveByCityState{
    static void run(Scanner sc){
        System.out.println("Enter City");
        String city=sc.next();
        for(Contact c:UC2_CreateContact.contacts)
            if(c.city.equals(city))
                System.out.println(c);
    }
}

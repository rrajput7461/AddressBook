import java.util.*;
public class UC4_EditContact{
    static void run(Scanner sc){
        System.out.println("Enter FirstName to Edit");
        String name=sc.next();
        for(Contact c:UC2_CreateContact.contacts)
            if(c.firstName.equals(name)){
                System.out.println("Enter New City");
                c.city=sc.next();
            }
    }
}

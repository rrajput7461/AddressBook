import java.util.*;
public class UC5_DeleteContact{
    static void run(Scanner sc){
        System.out.println("Enter FirstName to Delete");
        String name=sc.next();
        UC2_CreateContact.contacts.removeIf(c->c.firstName.equals(name));
    }
}

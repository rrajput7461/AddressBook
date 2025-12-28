import java.util.*;
public class UC3_InsertContact{
    static void run(Scanner sc){
        System.out.println("Enter FirstName LastName Address City State Zip Phone Email");
        UC2_CreateContact.contacts.add(new Contact(sc.next(),sc.next(),sc.next(),sc.next(),sc.next(),sc.next(),sc.next(),sc.next()));
    }
}

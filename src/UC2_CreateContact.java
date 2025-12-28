import java.util.*;
public class UC2_CreateContact{
    static List<Contact> contacts=new ArrayList<>();
    static void run(Scanner sc){
        System.out.println("Enter FirstName LastName Address City State Zip Phone Email");
        contacts.add(new Contact(sc.next(),sc.next(),sc.next(),sc.next(),sc.next(),sc.next(),sc.next(),sc.next()));
    }
}

import java.util.*;
public class UC8_SortByNameCity{
    static void run(Scanner sc){
        System.out.println("Enter City");
        String city=sc.next();
        UC2_CreateContact.contacts.stream().filter(c->c.city.equals(city)).sorted(Comparator.comparing(c->c.firstName)).forEach(System.out::println);
    }
}

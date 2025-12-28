import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        UC1_CreateAddressBook.run();
        UC2_CreateContact.run(sc);
        UC3_InsertContact.run(sc);
        UC4_EditContact.run(sc);
        UC5_DeleteContact.run(sc);
        UC6_RetrieveByCityState.run(sc);
        UC7_CountByCityState.run();
        UC8_SortByNameCity.run(sc);
        UC9_AddAddressBookType.run(sc);
        UC10_CountByType.run();
        UC11_AddMultipleTypes.run(sc);
    }
}

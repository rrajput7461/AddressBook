public class Contact{
    String firstName,lastName,address,city,state,zip,phone,email;
    Contact(String f,String l,String a,String c,String s,String z,String p,String e){
        firstName=f;lastName=l;address=a;city=c;state=s;zip=z;phone=p;email=e;
    }
    public String toString(){
        return firstName+" "+lastName+" "+city+" "+state;
    }
}

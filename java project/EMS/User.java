package LMS;

public class User {
   public   String name; 
   public   String email;
   public   String phonenumber;
   public  User(){
   } 
   public User(String name){
    this.name = name;
   }
   public User(String name, String email, String phonenumber){
    this.name = name;
    this.email = email;
    this.phonenumber = phonenumber;
   }
   public String getName(){
       return name;
    
   }
   public String getEmail(){
    return email;
 
}
public String getPhoneNumber(){
    return phonenumber;
 
}

}

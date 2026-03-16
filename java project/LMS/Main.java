package LMS;

import java.util.Scanner;

public class Main{
    static Scanner s;
    static Database database; 
    public static void main(String[] args) {
         database = new Database();
        System.out.println("welcome to Librarry Management\n"+"1.login\n"+"New User");
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        switch(n){
          case 1: login();
           case 2: newUser();
                      default: System.out.println("Login failed");         
                                       }
                                   }
     private static  void login() {
                System.out.println("entre phone number");
                String phonenumber = s.next();
                System.out.println("email");
                String email = s.next();
                int n=database.login(phonenumber, email);
               
                   if(n!=-1){
User user = database.getUser(n)

}else{
    return;
}
                   }
              }


              private static void newUser() {
                System.out.println("entre name");
                String name=s.next();
                System.out.println("entre phone number");
                String phonenumber=s.next();
                System.out.println("email");
                String email=s.next();
                System.out.println("1.admin\n. 2.Normal\n");
                int n2=s.next();
                if(n2==1){
                    User admin=new  Admin(name,email,phonenumber);
                    database.addUser(admin);
                }else{
                    User user=new  User(name,email,phonenumber);
                    database.addUser(user);
                }
            }
}


package LMS;

import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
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
                String phonenumber = sc.next();
                System.out.println("email");
                String email=sc.next();
                  throw new UnsupportedOperationException("Unimplemented method 'login'");
              }
              private static void newUser() {
                System.out.println("entre name");
                String name=sc.next();
                System.out.println("entre phone number");
                String phonenumber=sc.next();
                System.out.println("email");
                String email=sc.next();
                System.out.println("1.admin\n. 2.Normal\n");
                int n2=sc.next();
                if(n2==1){

                }else{

                }
            }
}


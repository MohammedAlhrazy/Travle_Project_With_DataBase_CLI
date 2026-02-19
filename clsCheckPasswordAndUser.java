
package travle_progect;

import java.util.Scanner;

public abstract class clsCheckPasswordAndUser {
    private static Scanner input=new Scanner(System.in);
    private static String password;
    private static String user;
    public static void setPassword(){
        System.out.println("enter the new password.it should be greater or equal 5 digit or numbers");
        password=input.nextLine();
        while(true){
            if(password.length()>=5){
                System.out.println(" corecct password");
                break;
            }
            else
                setPassword();
        }
    }
    
    public static void setUser(){
        System.out.println("enter the new user.it should be greater or equal 5 letters:");
        user=input.nextLine();
        while(true){
            if(user.length()>=5){
                System.out.println(" corecct user");
                break;
            }
            else
                setUser();
        }
    }

    public static String getPassword() {
        return password;
    }

    public static String getUser() {
        return user;
    }
    
}

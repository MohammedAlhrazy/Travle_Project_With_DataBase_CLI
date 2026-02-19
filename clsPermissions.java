
package travle_progect;
import java.sql.SQLException;
import java.util.ArrayList;

import java.util.Scanner;

public class clsPermissions
{   
    private static Scanner input=new Scanner(System.in);
    private static int choice;
    private static ArrayList <String> permission=new ArrayList<String>(); 
    private static ArrayList <String> UserName=new ArrayList<String>(); 
    
    public static void PermissionsMain() throws ClassNotFoundException, SQLException{
       
        clsCheckPasswordAndUser.setUser();
        clsCheckPasswordAndUser.setPassword();
        clsDealingWithDataBase.addUser(clsLoginPage.userName, clsCheckPasswordAndUser.getUser(), clsCheckPasswordAndUser.getPassword());
        System.out.println("  Please enter 1 for [yes] and 0 for [no]");
        
        System.out.println(" 1- Adding Users And Deleting Users ");
        addingUsersAndDeletingUsers();
        System.out.println(" 2- Trip Management ");
        tripManagement();
        System.out.println(" 3- Employees Management ");
        employeesManagement();
        System.out.println(" 4- Passenger Management ");
        passengerManagement();
        System.out.println(" 5- Reservation Management ");
        reservationsManagement();
        //System.out.println(" 6-  Reports ");
        //reports();
        System.out.println(" 7- Dealing With DataBase ");
        dealingWithDatabase();
        System.out.println(" _______ User Added Successfully _______");
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    }
    
    private static boolean Permissions(int choice)
    {
         return true?choice==1:false;
    }
    
    private static void Permissions(){
        choice=input.nextInt();
       if(choice==1)
           permission.add("1");
        else
          permission.add("0"); 
    }
    
   static void  addingUsersAndDeletingUsers() throws ClassNotFoundException, SQLException {
       choice=input.nextInt();
        if(Permissions(choice))
        {   System.out.println(" Do You Want Him To Add Users?");
            Permissions();
            System.out.println(" Do You Want Him To Delete Users?");
            Permissions();
            System.out.println(" Do You Want Him To Edit Users Info?");
            Permissions();
            System.out.println(" Do You Want Him To Viwe All Users Info?");
            Permissions();
            clsDealingWithDataBase.userPermissionAdd(permission, clsLoginPage.userName,clsCheckPasswordAndUser.getUser());
            permission.clear();

            
        }
        else
        {   permission.add("0");
            permission.add("0");
            permission.add("0");
            permission.add("0");
            clsDealingWithDataBase.userPermissionAdd(permission, clsLoginPage.userName,clsCheckPasswordAndUser.getUser());
            permission.clear();
        }
    }
    
    static void tripManagement() throws ClassNotFoundException, SQLException{
        choice=input.nextInt();
        if(Permissions(choice))
        {
            System.out.println(" Do You Want Him To Display The Avilable Tripe?");
            Permissions();
            System.out.println(" Do You Want Him To UpDate The Avilable Tripe?");
            Permissions();
            System.out.println(" Do You Want Him To Add New Tripe?");
            Permissions();
            System.out.println(" Do You Want Him To Delete Tripe?");
            Permissions();
            System.out.println(" Do You Want Him To Cancel Tripe?");
            Permissions();
            clsDealingWithDataBase.trip_permission(permission, clsLoginPage.userName,clsCheckPasswordAndUser.getUser());
            permission.clear();
        }
        else
        {
            permission.add("0");
            permission.add("0");
            permission.add("0");
            permission.add("0");
            permission.add("0");
            //add to database
            clsDealingWithDataBase.trip_permission(permission, clsLoginPage.userName,clsCheckPasswordAndUser.getUser());
            permission.clear();
        }
        
    }
    
    
    static void employeesManagement() throws ClassNotFoundException, SQLException{
        choice=input.nextInt();
        if(Permissions(choice))
        {
            System.out.println(" Whould You Like To Let Him Add Employess?");
            Permissions();
            System.out.println(" Whould You Like To Let Him Delete Employess?");
            Permissions();
            System.out.println(" Whould You Like To Let Him Edit Employess?");
            Permissions();
            System.out.println(" Whould You Like To Let Him Viwe All Employess?");
            Permissions();
            //add to database
            clsDealingWithDataBase.employees_permission(permission, clsLoginPage.userName,clsCheckPasswordAndUser.getUser());
            permission.clear();
        }
        else
        {
            permission.add("0");
            permission.add("0");
            permission.add("0");
            permission.add("0");
            //add to database
            clsDealingWithDataBase.employees_permission(permission, clsLoginPage.userName,clsCheckPasswordAndUser.getUser());
            permission.clear();
        }
    }
    
   
   static void passengerManagement() throws ClassNotFoundException, SQLException{
        choice=input.nextInt();
        if(Permissions(choice))
        {
            System.out.println(" Whould You Like To Let Him Add Passengers?");
            Permissions(); 
            System.out.println(" Whould You Like To Let Him Delete Passengers?");
            Permissions(); 
            System.out.println(" Whould You Like To Let Him Edit Info Of Passengers?");
            Permissions(); 
            System.out.println(" Whould You Like To Let Him Viwe All Passengers?");
            Permissions();  
            //add to database do not for get the person how add the user and when
            clsDealingWithDataBase.passengers_permission(permission, clsLoginPage.userName,clsCheckPasswordAndUser.getUser());
            permission.clear();
        }
        else
        {
            permission.add("0");
            permission.add("0");
            permission.add("0");
            permission.add("0");
            //add to database
            clsDealingWithDataBase.passengers_permission(permission, clsLoginPage.userName,clsCheckPasswordAndUser.getUser());
            permission.clear();
        }
    }
    
   static void reservationsManagement() throws ClassNotFoundException, SQLException{
        choice=input.nextInt();
        if(Permissions(choice))
        {
           System.out.println(" Whould You Like To Let Him Booking Tickit?");
           Permissions(); 
           System.out.println(" Whould You Like To Let Him Edit The Reservations?");
           Permissions(); 
           System.out.println(" Whould You Like To Let Him Viwe Details Of Reservations?");
           Permissions(); 
           System.out.println(" Whould You Like To Let Him Cancel Reservations?");
           Permissions();  
           //add to database
           clsDealingWithDataBase.reservations_permission(permission, clsLoginPage.userName,clsCheckPasswordAndUser.getUser());
           permission.clear();
        }
        else
        {
            permission.add("0");
            permission.add("0");
            permission.add("0");
            permission.add("0");
            //add to database
            clsDealingWithDataBase.reservations_permission(permission, clsLoginPage.userName,clsCheckPasswordAndUser.getUser());
            permission.clear();
        }
    }
   
   static void reports() throws ClassNotFoundException, SQLException{
        choice=input.nextInt();
        if(Permissions(choice))
        {
            System.out.println(" Whould You Like To Let Him Viwe All Reservations Trip?");
            Permissions();
            System.out.println(" Whould You Like To Let Him Make Counting For Number Of All Passengers?");
            Permissions();
            System.out.println(" Whould You Like To Let Him Viwe All Trip Canceled?");
            Permissions();
            //add to
           //clsDealingWithDataBase.(permission, clsLoginPage.userName,clsCheckPasswordAndUser.getUser());
            permission.clear();
        }
        else
        {
            permission.add("0");
            permission.add("0");
            permission.add("0");
            //add
            permission.clear();
        }
    }
    
   static void dealingWithDatabase() throws ClassNotFoundException, SQLException{
       choice=input.nextInt();
        if(Permissions(choice))
        {
           System.out.println(" Whould You Like To Let Him Change The Hosting?");
            Permissions();
            System.out.println(" Whould You Like To Let Him Change The DataBase?");
            Permissions();
            System.out.println(" Whould You Like To Let Him Change The Password Of DataBase?");
            Permissions();
            //add
            //clsDealingWithDataBase.(permission, clsLoginPage.userName,clsCheckPasswordAndUser.getUser());
            permission.clear();
        }
        else
        {
            permission.add("0");
            permission.add("0");
            permission.add("0");
            //add to
            permission.clear();
        } 
    }
    
    
    
    
}

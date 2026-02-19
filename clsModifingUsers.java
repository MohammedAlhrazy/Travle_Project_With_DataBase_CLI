
package travle_progect;
import java.sql.SQLException;
import java.util.Scanner;

public class clsModifingUsers {
    private static String password;
    private static String newuser;
    private static int id;
    private static Scanner input=new Scanner(System.in);
    private static int choice;
    
    
    
public static void MainMenue() throws ClassNotFoundException, SQLException
{   clsLogoAndTime.ModifingUsers();
    System.out.println("\t=============================================================================");
    System.out.println("\t=============================================================================");
    System.out.println("\t\t      [1] Add User       [2] Delete User");
    System.out.println("\t\t      [3] Alter User     [4] Show all users with thire passwords");
    System.out.println("\t=============================================================================");
    System.out.println("\t=============================================================================");
    Execution();
}

private static void Execution() throws ClassNotFoundException, SQLException
{   
    choice = input.nextInt();
    switch(choice)
    {   
        case 1:
            clsDealingWithDataBase.addtuser();
            break;
        case 2:
            clsDealingWithDataBase.deleuser();
            break;
        case 3:
            clsDealingWithDataBase.edituser();
            break;
        case 4:
           clsDealingWithDataBase.viewuser();
            break;
        default:
            System.out.println("\tThere is no choice like that.\n");
            MainMenue();
    }
}
 
 static void addUser() throws ClassNotFoundException, SQLException
{
    clsPermissions.PermissionsMain();
    clsDealingWithDataBase.addUser(clsLoginPage.userName,clsCheckPasswordAndUser.getUser(),clsCheckPasswordAndUser.getPassword());
    clsPrintAddedAndDeletedAndEdited.PrintAddedSuccess();
    clsCleanTheScreen.CleanTheScreen();
    MainScreen.MainMenue();
 }
 static void deleteUser() throws ClassNotFoundException, SQLException
{   
    System.out.println("Enter the id?");
    id=input.nextInt();
    clsDealingWithDataBase.deleteUser(clsLoginPage.userName,"delete",id);
    clsPrintAddedAndDeletedAndEdited.PrintDeletedSuccess();
    clsCleanTheScreen.CleanTheScreen();
    MainScreen.MainMenue();
}
 static void alterUser() throws SQLException, ClassNotFoundException
{   System.out.println("enter the id :");
    id=input.nextInt();
    clsCheckPasswordAndUser.setUser();
    clsCheckPasswordAndUser.setPassword();
    clsDealingWithDataBase.alterUser(clsCheckPasswordAndUser.getUser(), id, clsCheckPasswordAndUser.getPassword());
    clsPrintAddedAndDeletedAndEdited.PrintEditedSuccess();
    clsCleanTheScreen.CleanTheScreen();
    MainScreen.MainMenue();
}
 static void ViweAllUserWithPassword() throws ClassNotFoundException, SQLException{
    clsDealingWithDataBase.ViewAllUsers();
    clsCleanTheScreen.CleanTheScreen();
    MainScreen.MainMenue();
}
}

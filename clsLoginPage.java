
package travle_progect;
import java.sql.SQLException;
import java.util.Scanner;

public class clsLoginPage 
{   
    Scanner input=new Scanner(System.in);
    public static String userName;
    public static String password;
    
void LogeIn() throws SQLException, ClassNotFoundException
{   clsLogoAndTime.MainLogo();

    int counter=3;
    System.out.println("  Enter your user name:");
    userName=input.nextLine();
    System.out.println("  Enter your password:");
    password=input.nextLine();
    while(true)
    {
        if(clsDealingWithDataBase.CheckLoginPage(userName, password,"users"))
        {
            System.out.println("  Correct you can enter!");
            clsDealingWithDataBase.time_user_get_in_to_system(userName, password);
            MainScreen.MainMenue();
        }
        else if(clsDealingWithDataBase.CheckLoginPage(userName, password,"adminstrators"))
        {
            System.out.println("  Correct you can enter!");
            MainScreen.AdditionForAdminstrators();
        }
        else
        {
            System.out.println("  Wrong you can not enter try again you still have "+counter+" trying ");
            if(counter==0)
            {System.out.println("  Wrong you can not enter! the system will be lock now.");
             break;
            }
            counter--;
        }
        System.out.println("  Enter your user name:");
        userName=input.nextLine();
        System.out.println("  Enter your password:");
        password=input.nextLine();
    }
            
}
    
}
    
    
    


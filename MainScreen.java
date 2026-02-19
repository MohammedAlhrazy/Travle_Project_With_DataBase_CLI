
package travle_progect;
import java.sql.SQLException;
import java.util.Scanner;


public class MainScreen
{   
    private static Scanner input=new Scanner(System.in);
    private static int choice;
       
public MainScreen()
{
     
}

public static void MainMenue() throws ClassNotFoundException, SQLException
{   clsLogoAndTime.MainLogo();
    System.out.println("\t========================================================================================");
    System.out.println("\t========================================================================================");
    System.out.println("\t\t[1] Reservations Management                    [2] Travle Management");
    System.out.println("\t\t[3] Passenger Management                       [4] Employee Management");
    System.out.println("\t\t[5] Reports And Statistics                     [6] Users Management");
    System.out.println("\t========================================================================================");
    System.out.println("\t========================================================================================");
    choice=input.nextInt();
    ManagementChoice(choice);
}
    
private static void ManagementChoice(int choise) throws ClassNotFoundException, SQLException
{
    switch(choise)
    {
        case 1:
            clsReservationsManagement ReservationsManagement=new clsReservationsManagement();
            ReservationsManagement.MainMenue();
            break;
        case 2:
            clsTripManagement TripManagement=new clsTripManagement();
            TripManagement.MainMenue();
            break;  
        case 3:
            clsPassengerManagement PassengerManagement=new clsPassengerManagement();
            PassengerManagement.MainMenue();
            break; 
        case 4:
            clsEmployeeManagement EmployeeManagement=new clsEmployeeManagement() ;
            EmployeeManagement.MainMenue();
            break;
        case 5:
            clsReports r;
            System.out.println("you do not finsh it yet!!!!!!!!!!!!!!!!");
            MainMenue();
            break;
        case 6:
            clsModifingUsers ModifingUsers=new clsModifingUsers();
            ModifingUsers.MainMenue();
            break;
        default :
            System.out.println("Wrong choise.:");
            MainMenue();
    }
        
}

public static void AdditionForAdminstrators() throws ClassNotFoundException, SQLException
{   
    clsLogoAndTime .AdminStratorsForgensec();
    System.out.println("\t========================================================================================");
    System.out.println("\t========================================================================================");
    System.out.println("\t\t      [1] Reservations Management                    [2] Travle Management");
    System.out.println("\t\t      [3] Passenger Management                       [4] Employee Management");
    System.out.println("\t\t      [5] Reports And Statistics                     [6] Users Management");
    System.out.println("\t\t      [7] Show Changes On The System And MAke Forgensic.");
    System.out.println("\t========================================================================================");
    System.out.println("\t========================================================================================");
    choice=input.nextInt();
    ManagementChoiceForAdminStrators(choice);
    
}

private static void ManagementChoiceForAdminStrators(int choise) throws ClassNotFoundException, SQLException
{
    switch(choise)
    {
        case 1:
            clsReservationsManagement ReservationsManagement=new clsReservationsManagement();
            ReservationsManagement.MainMenue();
            break;
        case 2:
            clsTripManagement TripManagement=new clsTripManagement();
            TripManagement.MainMenue();
            break;
                
        case 3:
            clsPassengerManagement PassengerManagement=new clsPassengerManagement();
            PassengerManagement.MainMenue();
            break;
                
        case 4:
            clsEmployeeManagement EmployeeManagement=new clsEmployeeManagement() ;
            EmployeeManagement.MainMenue();
            break;
            
        case 5:
            clsReports r;
            break;
            
        case 6:
            clsModifingUsers ModifingUsers=new clsModifingUsers();
            ModifingUsers.MainMenue();
            break;
        
        case 7:
            AdminStratorsFoegensic.ACtions();
            break;
        default :
            System.out.println("Wrong choise! try again:");
            AdditionForAdminstrators();
    
    }
}
}

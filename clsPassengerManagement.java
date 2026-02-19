package travle_progect;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;
import travle_progect.clsLogoAndTime;



public class clsPassengerManagement extends clsPerson {
   static ArrayList<String> Pass=new ArrayList<String>();
   static private Scanner input =new Scanner(System.in);
   private int choice;
   private int getnumperofid;
   private int id;
   
   
public clsPassengerManagement() 
{

}

 
public void MainMenue() throws ClassNotFoundException, SQLException
{   clsCleanTheScreen.CleanTheScreenWithOutPress();
    clsLogoAndTime.ReservationsManagement();
    System.out.println("\t========================================================================================");
    System.out.println("\t========================================================================================");
    System.out.println("\t\t[1] Add Passengers                     [2] Show All Passengers");               
    System.out.println("\t\t[3] Update Information Passengers      [4] Delete Passengers");               
    System.out.println("\t========================================================================================");
    System.out.println("\t========================================================================================");
    Executing();

}


void Executing() throws ClassNotFoundException, SQLException
{
    choice = input.nextInt();
    switch(choice)
    {   
        case 1:
            clsDealingWithDataBase.addpass();
            break;
        case 2:
           clsDealingWithDataBase.viewepass();
            break;
        case 3:
           clsDealingWithDataBase.ediepass();
            break;
        case 4:
            clsDealingWithDataBase.delpass();
            break;
        default:
            System.out.println("\tThere is no choice like that.");
            MainMenue() ;
    }
} 

    public void AddPassengers() throws ClassNotFoundException, SQLException{

    super.setFirstName();
    Pass.add(super.getFirstName());
    super.setLaststName();
    Pass.add(super.getLaststName());
    super.setDirection();
    Pass.add(super.getDirection());
    super.setPhoneNumber();
    Pass.add(super.getPhoneNumber());
    super.setNumberOfIdCard();
    getnumperofid=super.getNumberOfIdCard();
    clsDealingWithDataBase.passengers(Pass, clsLoginPage.userName, getnumperofid);
    Pass.clear();
    clsPrintAddedAndDeletedAndEdited.PrintAddedSuccess();
    clsCleanTheScreen.CleanTheScreen();
    MainScreen.MainMenue();
    
}
    public void ShowAllPassengers() throws ClassNotFoundException, SQLException {
        
       clsDealingWithDataBase.ViewAllPassenger();
       clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    }
    public void UpdateInformationPassengers() throws SQLException, ClassNotFoundException {
        System.out.println(" Enter iD ?");
        id=input.nextInt();
        super.setFirstName();
        Pass.add(super.getFirstName());
        super.setLaststName();
        Pass.add(super.getLaststName());
        super.setDirection();
        Pass.add(super.getDirection());
        super.setPhoneNumber();
        Pass.add(super.getPhoneNumber());
        super.setNumberOfIdCard();
        getnumperofid=super.getNumberOfIdCard();
        clsDealingWithDataBase.updatepassengers(Pass, clsLoginPage.userName, getnumperofid, id);
        clsPrintAddedAndDeletedAndEdited.PrintEditedSuccess();
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    }
    public void DeletePassengers() throws ClassNotFoundException, SQLException {
        System.out.println(" Enter ID?");
        id=input.nextInt();
       clsDealingWithDataBase.DeletePassenger(id);
       clsPrintAddedAndDeletedAndEdited.PrintDeletedSuccess();
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    }

}

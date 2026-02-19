package travle_progect;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;
import static travle_progect.clsDealingWithDataBase.DealReservatios;



public class clsReservationsManagement extends clsPerson
{
    static  private Scanner input=new Scanner(System.in);
    private ArrayList<String> ticket= new ArrayList<String>();
    static   private int choice;
    private int NumberOfIdCard;
    private String SqlStatmint;
    private int id;
            
    
 void MainMenue() throws ClassNotFoundException, SQLException
{   clsCleanTheScreen.CleanTheScreenWithOutPress();
    clsLogoAndTime.ReservationsManagement();
    System.out.println("\t========================================================================================");
    System.out.println("\t========================================================================================");
    System.out.println("\t\t  [1] Ticket Reservation                 [2] Editing The Reservation");               
    System.out.println("\t\t  [3] Show The Detailes Of The Tripe     [4] Cancel The Reservation");               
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
            clsDealingWithDataBase.addres();
            break;
        case 2:
             clsDealingWithDataBase.edietres();
            break;
        case 3:
             clsDealingWithDataBase.vieweres();
            break;
        case 4:
             clsDealingWithDataBase.deleteres();
            break;
        default:
            System.out.println("\tThere is no choice like that.");
            MainMenue() ;
    }
}            

    public void TicketReservation () throws ClassNotFoundException, SQLException
    {
        super.setFirstName();
        ticket.add(super.getFirstName());
        super.setLaststName();
        ticket.add(super.getLaststName());
        super.setPhoneNumber();
        ticket.add(super.getPhoneNumber());
        super.setNumberOfIdCard();
        NumberOfIdCard=super.getNumberOfIdCard();
        clsDealingWithDataBase.reservatios(ticket,NumberOfIdCard, clsLoginPage.userName);
        clsPrintAddedAndDeletedAndEdited.PrintAddedSuccess();
        ticket.clear();
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    }
    
    public void EditingTheReservation() throws ClassNotFoundException, SQLException
    {
        System.out.println("enter the id of the reservation.");
        id=input.nextInt();
        super.setFirstName();
        ticket.add(super.getFirstName());
        super.setLaststName();
        ticket.add(super.getDirection());
        super.setPhoneNumber();
        ticket.add(super.getPhoneNumber());
        super.setNumberOfIdCard();
        NumberOfIdCard=super.getNumberOfIdCard();
        clsDealingWithDataBase.AlterReservatios(ticket,NumberOfIdCard,clsLoginPage.userName,id);
        ticket.clear();
        clsPrintAddedAndDeletedAndEdited.PrintEditedSuccess();
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
        
    }
    
    public void ShowTheDetailesOfTheTripe() throws ClassNotFoundException, SQLException
    {
        DealReservatios(SqlStatmint);
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    }
    
    public void CancelTheReservation() throws ClassNotFoundException, SQLException{
        System.out.println("enter the id of the reservation.");
        id=input.nextInt();
        clsDealingWithDataBase.CancelReservatios( id);
        clsPrintAddedAndDeletedAndEdited.PrintCanceledSuccess();
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    }
}

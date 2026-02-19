package travle_progect;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class clsTripManagement {
    private ArrayList<String> trip= new ArrayList<String>();
    private Scanner input=new Scanner(System.in);
    private float price; 
    private int choice;
    private int id;
    //عرض قائمه بالرحلات المتاحه الغاء الرحلات
    
public clsTripManagement(){
}

public void MainMenue() throws ClassNotFoundException, SQLException{
    clsCleanTheScreen.CleanTheScreenWithOutPress();
    clsLogoAndTime.TripManagement();
    System.out.println("\t========================================================================================");
    System.out.println("\t========================================================================================");
    System.out.println("\t\t[1] Add New Tripe                              [2] Update Information For Trip  ");               
    System.out.println("\t\t[3] Show All Information And Avilable Trip     [4] Delete Trip");               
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
            clsDealingWithDataBase.addtrip();
            break;
        case 2:
            clsDealingWithDataBase.editrip();
            break;
        case 3:
            clsDealingWithDataBase.viewtrip();
            break;
        case 4:
            clsDealingWithDataBase.deletrip();
            break;
        default:
            System.out.println("\tThere is no choice like that.");
            MainMenue() ;
    }
} 

public void AddNewTripe() throws SQLException, ClassNotFoundException {
        clsVariavleOfTrip.setDirection();
        trip.add(clsVariavleOfTrip.getDirection());
        clsVariavleOfTrip.setTake_of_time();
        trip.add(clsVariavleOfTrip.getTake_of_time());
        clsVariavleOfTrip.setLanding_time();
        trip.add(clsVariavleOfTrip.getLanding_time());
        clsVariavleOfTrip.setDate_to_back();
        trip.add(clsVariavleOfTrip.getDate_to_back());
        clsVariavleOfTrip.setPrice();
        price=clsVariavleOfTrip.getPrice();
        clsDealingWithDataBase.addtrip(clsLoginPage.userName,trip,price);
        clsPrintAddedAndDeletedAndEdited.PrintAddedSuccess();
        trip.clear();
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    }
    

public void UpdateInformationForTrip() throws ClassNotFoundException, SQLException {
        System.out.println(" Enter the id of the Trip.");
        id=input.nextInt();
        clsVariavleOfTrip.setDirection();
        trip.add(clsVariavleOfTrip.getDirection());
        clsVariavleOfTrip.setTake_of_time();
        trip.add(clsVariavleOfTrip.getTake_of_time());
        clsVariavleOfTrip.setLanding_time();
        trip.add(clsVariavleOfTrip.getLanding_time());
        clsVariavleOfTrip.setDate_to_back();
        trip.add(clsVariavleOfTrip.getDate_to_back());
        clsVariavleOfTrip.setPrice();
        price=clsVariavleOfTrip.getPrice();
        clsDealingWithDataBase.updatetrip(clsLoginPage.userName,trip,price,id);
        clsPrintAddedAndDeletedAndEdited.PrintEditedSuccess();
        trip.clear();
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    }

    public void ShowAllInformationAndAvilableTrip() throws SQLException, ClassNotFoundException {
        clsDealingWithDataBase.ViweAllTrip();
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    }   

public void DeleteTrip() throws ClassNotFoundException, SQLException {
        System.    out.println(" Enter the id of trip?");
        id=input.nextInt();
        clsDealingWithDataBase.deleteTrip(id);
        clsPrintAddedAndDeletedAndEdited.PrintDeletedSuccess();
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    }
       
}

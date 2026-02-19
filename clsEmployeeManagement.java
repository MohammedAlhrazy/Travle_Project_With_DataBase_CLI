package travle_progect;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;
import static travle_progect.clsPassengerManagement.Pass;


public class clsEmployeeManagement extends clsPerson {
    static ArrayList<String> Emp=new ArrayList<String>();
    static private Scanner input =new Scanner(System.in);
    private int choice;
    private int getnumperofid;
    private int id;
    
    
    public clsEmployeeManagement() {

    }
    
    public void MainMenue() throws ClassNotFoundException, SQLException
{   clsCleanTheScreen.CleanTheScreenWithOutPress();
    clsLogoAndTime.EmployeesManagement();
    System.out.println("\t========================================================================================");
    System.out.println("\t========================================================================================");
    System.out.println("\t\t[1] Add Employees                     [2] Show All Employees");               
    System.out.println("\t\t[3] Update Information Employees      [4] Delete Employees");               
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
            clsDealingWithDataBase.addemp();
            break;
        case 2:
            clsDealingWithDataBase.viewemp();
            break;
        case 3:
            clsDealingWithDataBase.ediemp();
            break;
        case 4:
            clsDealingWithDataBase.delemp();
            break;
        default:
            System.out.println("\tThere is no choice like that.");
            MainMenue() ;
    }
} 

    public  void AddEmployees() throws ClassNotFoundException, SQLException{
        super.setFirstName();
        Emp.add(super.getFirstName());
        super.setLaststName();
        Emp.add(super.getLaststName());
        Emp.add(super.getAddress());
        super.setWorkIn();
        Emp.add(super.getWorkIn());
        super.setPhoneNumber();
        Emp.add(super.getPhoneNumber());
        super.setAddress();
        super.setNumberOfIdCard();
        getnumperofid=super.getNumberOfIdCard();
        clsDealingWithDataBase.employees(Emp, clsLoginPage.userName, getnumperofid);
        Emp.clear();
        clsPrintAddedAndDeletedAndEdited.PrintAddedSuccess();
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    
}
    public void ShowAllEmployees() throws ClassNotFoundException, SQLException {
        
        clsDealingWithDataBase.ViewAllEmployee();
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    }
    public void UpdateInformationEmployees() throws SQLException, ClassNotFoundException {
        System.out.println(" Enter iD ?");
        id=input.nextInt();
        super.setFirstName();
        Emp.add(super.getFirstName());
        super.setLaststName();
        Emp.add(super.getLaststName());
        super.setPhoneNumber();
        Emp.add(super.getPhoneNumber());
        super.setAddress();
        Emp.add(super.getAddress());
        super.setWorkIn();
        Emp.add(super.getWorkIn());
        super.setNumberOfIdCard();
        getnumperofid=super.getNumberOfIdCard();
        clsDealingWithDataBase.updateEmployees(Emp,clsLoginPage.userName , getnumperofid, id);
        Emp.clear();
        clsPrintAddedAndDeletedAndEdited.PrintEditedSuccess();
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    }
    public void DeleteEmployees() throws ClassNotFoundException, SQLException {
        System.out.println(" Enter ID?");
        id=input.nextInt();
        clsDealingWithDataBase.deleteEmployees(id);
        clsPrintAddedAndDeletedAndEdited.PrintDeletedSuccess();
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    }


}

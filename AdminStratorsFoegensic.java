
package travle_progect;

import java.sql.SQLException;
import java.util.Scanner;

public class AdminStratorsFoegensic 
{   private static Scanner input=new Scanner(System.in);
    private static int choice;
    public static void ACtions() throws ClassNotFoundException, SQLException
    {   System.out.println("\t========================================================================================");
        System.out.println("\t========================================================================================");
        System.out.println("\t\t\t    [1] Deleted Info          [2] Info That Has Changed");
        System.out.println("\t\t\t    [3] Forgensec Users Who Get into The System.");
        System.out.println("\t========================================================================================");
        System.out.println("\t========================================================================================");
        choice=input.nextInt();
        MAngTheChoice(choice);
    }
    
    private static void MAngTheChoice(int choice) throws ClassNotFoundException, SQLException
    {
        switch(choice)
        {
            case 1:
                DeletedInfo();
                break;
            case 2:
                ChangesInfo();
                break;
            case 3:
                 Forgensec();
                break;
            default:
                System.out.println("  The is not choise like that Try again.");
                ACtions();
        }
    }
    
    private static void DeletedInfo()
    {
        //got and call the data base
    }
    
    private static void ChangesInfo()
    {
        //get data from database
    }
    
    private static void Forgensec() throws ClassNotFoundException, SQLException
    {
        clsDealingWithDataBase.forgensec();
    }
}


package travle_progect;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Calendar;
import java.time.LocalDate;

 public class clsLogoAndTime 
{
   static  private SimpleDateFormat TimeFormat=new SimpleDateFormat("hh:mm:ss:a"); 
  static  private  Calendar calendar =Calendar.getInstance();
  static private String time=TimeFormat.format(calendar.getTime());
  static private LocalDate localDate=LocalDate.now();
        
public static void MainLogo()
{   
    System.out.println("                                               ===========================================");
    System.out.println("                                                           AL-hrazy Airebort");
    System.out.println("                                               ===========================================");
    Time();
}

public static void Time()
{
    System.out.println("\t\t\tDate: "+localDate+"\n\t\t\tTime: "+time);
}

public static String getTime() 
{
    return time;
}

public static LocalDate getLocalDate()
{
    return localDate;
}

public static void ModifingUsers()
{
    System.out.println("                                               ===========================================");
    System.out.println("                                                           Modifing Users Page");
    System.out.println("                                               ===========================================");
    Time();
}

public static void LoginPage()
{
    System.out.println("                                               ===========================================");
    System.out.println("                                                                Loge In Page");
    System.out.println("                                               ===========================================");
    Time();
}

public static void PassengerManagement()
{
    System.out.println("                                               ===========================================");
    System.out.println("                                                         Passenger Management Page");
    System.out.println("                                               ===========================================");
    Time();    
}

public static void ReservationsManagement()
{
    System.out.println("                                               ===========================================");
    System.out.println("                                                      Reservations Management Page");
    System.out.println("                                               ===========================================");
    Time();
}

public static void TripManagement()
{
    System.out.println("                                               ===========================================");
    System.out.println("                                                           Trip Management Page");
    System.out.println("                                               ===========================================");
    Time();
}

public static void EmployeesManagement()
{
    System.out.println("                                               ===========================================");
    System.out.println("                                                         Employee Management Page");
    System.out.println("                                               ===========================================");
    Time();
}

public static void  Reports()
{
    System.out.println("                                               ===========================================");
    System.out.println("                                                              Reports Page");
    System.out.println("                                               ===========================================");
    Time();
}

public static void  AdminStratorsForgensec()
{
    System.out.println("                                               =============================================");
    System.out.println("                                                       AdminStrators Forgensec Page");
    System.out.println("                                               =============================================");
    Time();
}

















}

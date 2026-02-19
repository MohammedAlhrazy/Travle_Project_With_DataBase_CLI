
package travle_progect;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Scanner;



public class clsDealingWithDataBase {
    Scanner input = new Scanner(System.in);
    // to connect to the database and execute prosses on it
    static  private Connection connection = null;
    // to get date from database
    static private Statement statement = null;
    // to execute the orears on database
    static private PreparedStatement preparedStatement = null;
    // to read from database
    static  private ResultSet resultSet = null;
    static  private String localhost = "localhost:3306";
    static private String name_of_database = "TravleProject";
    static private String user_of_the_database = "root";
    static private String table_of_the_database="TripManagement";
    static private String dataBasepassword = "123456";
    static private String id;
    static private String added_by;
    static private String user_name;
    static private String password;
    static private String date_added;
    static private String time_added ;
    static private String first_name;
    static private String last_name;
    static private int id_card_number;
    static private String  phone_number;
    static private String work_in;
    static private String date_to_back;
    static private String landing_date;
    static private String take_of_date;
    static private String direction;
    static private String date_get_in;
    static private String time_get_in;
    static private String address;
    static private float price;

    
    
    
    
    public static void trips_deleted_update(int ID,String del_up_by,String kind) throws SQLException, ClassNotFoundException{
        ControlAllThings();
        resultSet = statement.executeQuery(String.format("select * from %s where id=%d", "trips",ID));
        while (resultSet.next())
        {   
            direction = resultSet.getString("direction");
            take_of_date = resultSet.getString("take_of_date");
            landing_date = resultSet.getString("landing_date");
            date_to_back = resultSet.getString("date_to_back");
            price = resultSet.getFloat("price");
            time_added=resultSet.getString("time_added");        
            date_added=resultSet.getString("date_added");
            connection.prepareStatement(String.format("insert into users(added_by,user_name,password,date_added,time_added)"
                    + " values('%s','%s','%s','%s','%s','%s','%s','%s','%s')",del_up_by,kind,direction,take_of_date,landing_date,
                    date_to_back,price,date_added,connection));
    }
        
    }
    
    public static void ShowAvilableTrip() throws ClassNotFoundException, SQLException
    {
        ControlAllThings();
        resultSet = statement.executeQuery("select * from trips");
        while (resultSet.next())
        {
            id=resultSet.getString("id");
            added_by=resultSet.getString("added_by");
            direction = resultSet.getString("direction");
            take_of_date = resultSet.getString("take_of_date");
            landing_date = resultSet.getString("landing_date");
            date_to_back = resultSet.getString("date_to_back");
            price = resultSet.getFloat("price");
            time_added=resultSet.getString("time_added");        
            date_added=resultSet.getString("date_added");
            System.out.println(String.format("%-2s %-15s %-20s %-11% %-11s %-11s %-7f %-11s %-11s",id,added_by,
                    direction,take_of_date,landing_date,date_to_back,price,time_added,date_added));               
    }   
}   


private static void CommonVariable(String table) throws ClassNotFoundException, SQLException
{
    ControlAllThings();       
    System.out.println(String.format("%-2s %-15s %-15s %-15s %-11s %-14s %-11s %-11s %-11s","id","added by","first name","last name","id card number",
                "phone number","direction","date added","time added")); 
     resultSet = statement.executeQuery(String.format("select * from %s ",table));
    while(resultSet.next())
    {   id=resultSet.getString("id");
        added_by=resultSet.getString("added_by");
        first_name=resultSet.getString("first_name");
        last_name=resultSet.getString("last_name");
        id_card_number=resultSet.getInt("id_card_number");
        phone_number=resultSet.getString("phone_number");
        time_added=resultSet.getString("time_added");        
        date_added=resultSet.getString("date_added");
        direction=resultSet.getString("direction");
        System.out.println(String.format("%-2s %-15s %-15s %-15s %-11s %-14s %-11s %-11s %-11s",id,added_by,first_name,last_name,id_card_number,
        phone_number,direction,date_added,time_added));       
                
                }
}   
public static void ViewAllEmployee() throws SQLException, ClassNotFoundException{
    ControlAllThings();       
    System.out.println(String.format("%-2s %-15s %-15s %-15s %-11s %-14s %-14s %-14s %-11s %-11s","id","added by","first name","last name","id card number",
                "phone number","adress","work in","date added","time added")); 
    resultSet = statement.executeQuery("select * from employees");
    while(resultSet.next())
    {   id=resultSet.getString("id");
        added_by=resultSet.getString("added_by");
        first_name=resultSet.getString("first_name");
        last_name=resultSet.getString("last_name");
        id_card_number=resultSet.getInt("id_card_number");
        phone_number=resultSet.getString("phone_number");
        address=resultSet.getString("address");
        work_in=resultSet.getString("work_in");
        time_added=resultSet.getString("time_added");        
        date_added=resultSet.getString("date_added");
        System.out.println(String.format("%-2s %-15s %-15s %-15s      %-11s %-14s %-11s %-11s %-11s",id,added_by,first_name,last_name,id_card_number,
        phone_number,address,work_in,date_added,time_added));       
                
                }
}

public static void addUser(String added_by,String user_name,String password) throws SQLException, ClassNotFoundException
{
    ControlAllThings();

    connection.prepareStatement(String.format("insert into users(added_by,user_name,password,date_added,time_added) values('%s','%s','%s','%s','%s')"
    ,added_by,user_name,password,clsLogoAndTime.getLocalDate(),clsLogoAndTime.getTime())).executeUpdate();
}    
    
public static void alterUser(String newUser,int id,String password) throws SQLException, ClassNotFoundException
{   //check the input
    ControlAllThings();
    //connection.prepareStatement(String.format("insert into users set user_name=%s  where email='alhr@azy'\"",username,ID)).executeUpdate();
    connection.prepareStatement(String.format("update users set user_name='%s',password='%s'  where id='%d'",newUser,password,id)).executeUpdate();
}    

///////i have not complate them yet
/*              |
|     |
|                   |
| employees_deleted_update   |
|        |
|                  |
| passengers_deleted_update  |
|       |
| report_permission          |
|     |
|                 |
| reservatios_deleted_update |
|                 |
|         |
| */

///////////////users permissions

static boolean chec(String colom,String table) throws SQLException{
    
    resultSet = statement.executeQuery(String.format("select %s from %s where username='%s'",colom,table,clsLoginPage.userName));
    while(resultSet.next()){
        String result=resultSet.getString(colom);
        if(result.equals("1"))
             return true ;
    }
    return false;
}

public static void addres() throws SQLException, ClassNotFoundException{ 
    if(chec("add_res","reservations_permission")){
        clsReservationsManagement ReservationsManagement=new clsReservationsManagement();
        ReservationsManagement.TicketReservation();
    }else
    {
        System.out.println(" Access Denied You Do not Have Permission .....");
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    } 
}
public static void deleteres() throws SQLException, ClassNotFoundException{
    resultSet = statement.executeQuery(String.format("select delete_res from reservations_permission where username='%s'",clsLoginPage.userName));
    if(chec("delete_res","reservations_permission")){
         clsReservationsManagement ReservationsManagement=new clsReservationsManagement();
        ReservationsManagement.CancelTheReservation();
    }else
    {
        System.out.println(" Access Denied You Do not Have Permission .....");
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    } 
}
public static void edietres() throws SQLException, ClassNotFoundException{
    if(chec("edit_res","reservations_permission")){
          clsReservationsManagement ReservationsManagement=new clsReservationsManagement();
        ReservationsManagement.EditingTheReservation();
    }else
    {
        System.out.println(" Access Denied You Do not Have Permission .....");
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    } 
}

public static void vieweres() throws SQLException, ClassNotFoundException{
    if(chec("viwe_all_info","reservations_permission")){
        clsReservationsManagement ReservationsManagement=new clsReservationsManagement();
            ReservationsManagement.ShowTheDetailesOfTheTripe();
    }else
    {
        System.out.println(" Access Denied You Do not Have Permission .....");
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    } 
}


public static void addpass() throws SQLException, ClassNotFoundException{
    if(chec("add_pass","passengers_permission")){
        clsPassengerManagement PassengerManagement=new clsPassengerManagement();
        PassengerManagement.AddPassengers();
    }else
    {
        System.out.println(" Access Denied You Do not Have Permission .....");
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    } 
}
public static void delpass() throws SQLException, ClassNotFoundException{
    if(chec("delete_pass","passengers_permission")){
       clsPassengerManagement PassengerManagement=new clsPassengerManagement();
        PassengerManagement.DeletePassengers();
    }else
    {
        System.out.println(" Access Denied You Do not Have Permission .....");
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    } 
}
public static void ediepass() throws SQLException, ClassNotFoundException{
    if(chec("edit_pass","passengers_permission")){
        clsPassengerManagement PassengerManagement=new clsPassengerManagement();
        PassengerManagement.UpdateInformationPassengers();
    }else
    {
        System.out.println(" Access Denied You Do not Have Permission .....");
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    } 
}
public static void viewepass() throws SQLException, ClassNotFoundException{
    if(chec("viwe_all_info","passengers_permission")){
        clsPassengerManagement PassengerManagement=new clsPassengerManagement();
        PassengerManagement.ShowAllPassengers();
    }else
    {
        System.out.println(" Access Denied You Do not Have Permission .....");
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    } 
}

public static void addemp() throws SQLException, ClassNotFoundException{
    if(chec("add_emp","employees_permission")){
        clsEmployeeManagement EmployeeManagement=new clsEmployeeManagement ();
        EmployeeManagement.AddEmployees();
    }else
    {
        System.out.println(" Access Denied You Do not Have Permission .....");
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    } 
}
public static void delemp() throws SQLException, ClassNotFoundException{
    if(chec("delete_emp","employees_permission")){
        clsEmployeeManagement EmployeeManagement=new clsEmployeeManagement ();
        EmployeeManagement.DeleteEmployees();
    }else
    {
        System.out.println(" Access Denied You Do not Have Permission .....");
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    } 
}
public static void ediemp() throws SQLException, ClassNotFoundException{
    if(chec("edit_emp","employees_permission")){
        clsEmployeeManagement EmployeeManagement=new clsEmployeeManagement ();
        EmployeeManagement.UpdateInformationEmployees();
    }else
    {
        System.out.println(" Access Denied You Do not Have Permission .....");
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    } 
}
public static void viewemp() throws SQLException, ClassNotFoundException{
    if(chec("viwe_all_info","employees_permission")){
        clsEmployeeManagement EmployeeManagement=new clsEmployeeManagement ();
        EmployeeManagement.ShowAllEmployees();
    }else
    {
        System.out.println(" Access Denied You Do not Have Permission .....");
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    } 
}

public static void addtrip() throws SQLException, ClassNotFoundException{
    if(chec("add_trip","trip_permission")){
        clsTripManagement TripManagement=new clsTripManagement ();
             TripManagement.AddNewTripe();
    }else
    {
        System.out.println(" Access Denied You Do not Have Permission .....");
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    } 
}
public static void deletrip() throws SQLException, ClassNotFoundException{
    if(chec("delete_trip","trip_permission")){
        clsTripManagement TripManagement=new clsTripManagement ();
            TripManagement.DeleteTrip();
    }else
    {
        System.out.println(" Access Denied You Do not Have Permission .....");
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    } 
}
public static void editrip() throws SQLException, ClassNotFoundException{
    if(chec("edit_trip","trip_permission")){
         clsTripManagement TripManagement=new clsTripManagement ();
             TripManagement.UpdateInformationForTrip();
    }else
    {
        System.out.println(" Access Denied You Do not Have Permission .....");
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    } 
}
public static void viewtrip() throws SQLException, ClassNotFoundException{
    if(chec("viwe_all_info","trip_permission")){
         clsTripManagement TripManagement=new clsTripManagement ();
             TripManagement.ShowAllInformationAndAvilableTrip();
    }else
    {
        System.out.println(" Access Denied You Do not Have Permission .....");
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    } 
}

public static void addtuser () throws SQLException, ClassNotFoundException{
    if(chec("add_users","user_permission")){
        clsModifingUsers.addUser();
        
    }else
    {
        System.out.println(" Access Denied You Do not Have Permission .....");
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    } 
}
public static void deleuser() throws SQLException, ClassNotFoundException{
    if(chec("delete_users","user_permission")){
        clsModifingUsers.deleteUser();
    }else
    {
        System.out.println(" Access Denied You Do not Have Permission .....");
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    } 
}
public static void edituser () throws SQLException, ClassNotFoundException{
    if(chec("edit_users","user_permission")){
       clsModifingUsers.alterUser();
    }else
    {
        System.out.println(" Access Denied You Do not Have Permission .....");
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    } 
}
public static void viewuser() throws SQLException, ClassNotFoundException{
    if(chec("viwe_all_info","user_permission")){
        clsModifingUsers.ViweAllUserWithPassword();
    }else
    {
        System.out.println(" Access Denied You Do not Have Permission .....");
        clsCleanTheScreen.CleanTheScreen();
        MainScreen.MainMenue();
    } 
}


public static void adminstrators(ArrayList<String> Permission,ArrayList<String> AddBy) throws ClassNotFoundException, SQLException{
    ControlAllThings();
    connection.prepareStatement(String.format("insert into adminstrators(add_by,username,password,date_added,time_added)"
    + " values('%s','%s','%s','%s','%s')",AddBy.get(0),Permission.get(0),Permission.get(1),clsLogoAndTime.getLocalDate(),clsLogoAndTime.getTime())).executeUpdate();
}
public static void time_user_get_in_to_system(String username,String password) throws ClassNotFoundException, SQLException{
    ControlAllThings();
    connection.prepareStatement(String.format("insert into users_get_into_the_system(user_name,password,date_get_in,time_get_in)"
    + " values('%s','%s','%s','%s')",username,password,clsLogoAndTime.getLocalDate(),clsLogoAndTime.getTime())).executeUpdate();
}

public static void forgensec() throws ClassNotFoundException, SQLException{
    ControlAllThings();
    System.out.println(String.format("%-2s %-15s %-15s %-11s %-11s","id","user name","password","date get in","time get in"));
    resultSet = statement.executeQuery("select * from users_get_into_the_system");
    while(resultSet.next())
    {   id=resultSet.getString("id");
        user_name=resultSet.getString("user_name");
        password=resultSet.getString("password");
        date_get_in=resultSet.getString("date_get_in");
        time_get_in=resultSet.getString("time_get_in");
        System.out.println(String.format("%-2s %-15s %-15s %-11s %-11s ",id,user_name,password,date_get_in,time_get_in));
    }
}

public static void employees_deleted_update(ArrayList<String> Permission,ArrayList<String> AddBy) throws ClassNotFoundException, SQLException{
    ControlAllThings();
    connection.prepareStatement(String.format("insert into employees(del_up_by,kaind,first_name,last_name,id_card_number,phone_number,address,work_in"
            + "date_del,time_del) values('%s','%s','%s','%s','%s','%s','%s','%s')",AddBy.get(0),Permission.get(0),Permission.get(1),
            Permission.get(2),Permission.get(3),Permission.get(4),Permission.get(5),clsLogoAndTime.getLocalDate(),clsLogoAndTime.getTime())).executeUpdate();
}

public static void updateEmployees(ArrayList<String> Permission,String addedBy,int getnumperofid,int ID) throws SQLException{
    connection.prepareStatement(String.format("update employees set added_by='%s',first_name='%s',last_name='%s',id_card_number='%s',phone_number='%s'"
            + ",address='%s',work_in='%s',date_added='%s',time_added='%s' where id='%d' ",addedBy,Permission.get(0),Permission.get(1),
            Permission.get(2),getnumperofid,Permission.get(3),Permission.get(4),clsLogoAndTime.getLocalDate(),clsLogoAndTime.getTime(),ID)).executeUpdate();
}

public static void employees(ArrayList<String> Permission,String AddedDY,int getnumperofid) throws ClassNotFoundException, SQLException{
    ControlAllThings();
    connection.prepareStatement(String.format("insert into employees(added_by,first_name,last_name,id_card_number,phone_number,address,work_in"
            + ",date_added,time_added) values('%s','%s','%s','%s','%s','%s','%s','%s','%s')",AddedDY,Permission.get(0),Permission.get(1),
           getnumperofid  ,Permission.get(2),Permission.get(3),Permission.get(4),clsLogoAndTime.getLocalDate(),clsLogoAndTime.getTime())).executeUpdate();
}
public static void deleteEmployees(int ID) throws ClassNotFoundException, SQLException{
    ControlAllThings();
    connection.prepareStatement(String.format("delete from employees where id=%d",ID)).executeUpdate();
}

public static void trips(ArrayList<String> Permission,ArrayList<String> AddBy) throws ClassNotFoundException, SQLException{
    ControlAllThings();
    connection.prepareStatement(String.format("insert into trips(added_by,direction,take_of_date,landing_date,date_to_back,price,"
            + "date_added,time_added) values('%s','%s','%s','%s','%s','%s','%s','%s')",AddBy.get(0),Permission.get(0),Permission.get(1),
            Permission.get(2),Permission.get(3),Permission.get(4),clsLogoAndTime.getLocalDate(),clsLogoAndTime.getTime())).executeUpdate();
}

public static void DealReservatios(String SqlStatmint) throws ClassNotFoundException, SQLException{
    ControlAllThings();
     System.out.println(String.format("%-2s %-15s %-15s %-15s %-11s %-14s %-11s %-11s","id","added by","first name","last name","id card number",
                "phone number","date added","time added")); 
    resultSet = statement.executeQuery("select * from reservatios");
    while(resultSet.next())
    {   id=resultSet.getString("id");
        added_by=resultSet.getString("added_by");
        first_name=resultSet.getString("first_name");
        last_name=resultSet.getString("last_name");
        id_card_number=resultSet.getInt("id_card_number");
        phone_number=resultSet.getString("phone_number");
        time_added=resultSet.getString("time_added");        
        date_added=resultSet.getString("date_added");
        System.out.println(String.format("%-2s %-15s %-15s %-15s %-11s %-14s %-11s  %-11s",id,added_by,first_name,last_name,id_card_number,
        phone_number,date_added,time_added));       
                
                }
    
}


public static void reservatios(ArrayList<String> Permission,int NumberOfIdCard,String AddedBy) throws ClassNotFoundException, SQLException{
    ControlAllThings();
    connection.prepareStatement(String.format("insert into reservatios(added_by,first_name,last_name,id_card_number,phone_number,"
            + "date_added,time_added) values('%s','%s','%s','%s','%s','%s','%s')",AddedBy,Permission.get(0),Permission.get(1),
            NumberOfIdCard,Permission.get(2),clsLogoAndTime.getLocalDate(),clsLogoAndTime.getTime())).executeUpdate();
}

public static void CancelReservatios(int ID) throws ClassNotFoundException, SQLException{
    ControlAllThings();
    connection.prepareStatement(String.format("delete from reservatios where id='%d'",ID)).executeUpdate();
}

public static void AlterReservatios(ArrayList<String> Permission,int NumberOfIdCard,String AddedBy,int ID) throws ClassNotFoundException, SQLException{
    ControlAllThings();
    connection.prepareStatement(String.format("update reservatios set added_by='%s', first_name='%s',last_name='%s',id_card_number='%d'"
            + ",phone_number='%s',date_added='%s',time_added='%s' where id='%d'",AddedBy,Permission.get(0),Permission.get(1),
            NumberOfIdCard,Permission.get(2),clsLogoAndTime.getLocalDate(),clsLogoAndTime.getTime(),ID)).executeUpdate();
}

public static void DeletePassenger(int ID) throws ClassNotFoundException, SQLException{
    ControlAllThings();
    connection.prepareStatement(String.format("delete from passengers where id='%d'",ID)).executeUpdate();
}

public static void updatepassengers(ArrayList<String> Permission,String addedBy,int getnumperofid,int ID) throws SQLException{
    connection.prepareStatement(String.format("update passengers set added_by='%s',first_name='%s',last_name='%s',id_card_number='%d',phone_number='%s',direction='%s',"
            + "date_added='%s',time_added='%s' where id='%d' ",addedBy,Permission.get(0),Permission.get(1),
            getnumperofid,Permission.get(2),Permission.get(3),clsLogoAndTime.getLocalDate(),clsLogoAndTime.getTime(),ID)).executeUpdate();
}

public static void passengers(ArrayList<String> Permission,String addedBy,int getnumperofid) throws ClassNotFoundException, SQLException{
    ControlAllThings();
    connection.prepareStatement(String.format("insert into passengers(added_by,first_name,last_name,id_card_number,phone_number,direction,"
            + "date_added,time_added) values('%s','%s','%s','%s','%s','%s','%s','%s')",addedBy,Permission.get(0),Permission.get(1),
            getnumperofid,Permission.get(2),Permission.get(3),clsLogoAndTime.getLocalDate(),clsLogoAndTime.getTime())).executeUpdate();
}

public static void trip_permission(ArrayList<String> Permission,String AddBy,String username) throws ClassNotFoundException, SQLException{
    ControlAllThings();
    connection.prepareStatement(String.format("insert into trip_permission(give_by,username,add_trip,delete_trip,edit_trip,viwe_all_info,"
            + "date_added,time_added) values('%s','%s','%s','%s','%s','%s','%s','%s')",AddBy,username,Permission.get(0),Permission.get(1),
            Permission.get(2),Permission.get(3),clsLogoAndTime.getLocalDate(),clsLogoAndTime.getTime())).executeUpdate();
    
}

public static void reservations_permission(ArrayList<String> Permission,String AddBy,String username) throws ClassNotFoundException, SQLException{
    ControlAllThings();
    connection.prepareStatement(String.format("insert into reservations_permission(give_by,username,add_res,delete_res,edit_res,viwe_all_info,"
            + "date_added,time_added) values('%s','%s','%s','%s','%s','%s','%s','%s')",AddBy,username,Permission.get(0),Permission.get(1),
            Permission.get(2),Permission.get(3),clsLogoAndTime.getLocalDate(),clsLogoAndTime.getTime())).executeUpdate();
    
}

public static void userPermissionAdd(ArrayList<String> Permission,String AddBy,String username) throws ClassNotFoundException, SQLException{
    ControlAllThings();
    connection.prepareStatement(String.format("insert into user_permission(give_by,username,add_users,delete_users,edit_users,viwe_all_info,"
            + "date_added,time_added) values('%s','%s','%s','%s','%s','%s','%s','%s')",AddBy,username,Permission.get(0),Permission.get(1),
            Permission.get(2),Permission.get(3),clsLogoAndTime.getLocalDate(),clsLogoAndTime.getTime())).executeUpdate();   
}

public static void employees_permission(ArrayList<String> Permission,String AddBy,String username) throws ClassNotFoundException, SQLException{
    ControlAllThings();
    connection.prepareStatement(String.format("insert into employees_permission(give_by,username,add_emp,delete_emp,edit_emp,viwe_all_info,"
            + "date_added,time_added) values('%s','%s','%s','%s','%s','%s','%s','%s')",AddBy,username,Permission.get(0),Permission.get(1),
            Permission.get(2),Permission.get(3),clsLogoAndTime.getLocalDate(),clsLogoAndTime.getTime())).executeUpdate();
    
}

public static void passengers_permission(ArrayList<String> Permission,String AddBy,String username) throws ClassNotFoundException, SQLException{
    ControlAllThings();
    connection.prepareStatement(String.format("insert into passengers_permission(give_by,username,add_pass,delete_pass,edit_pass,viwe_all_info,"
            + "date_added,time_added) values('%s','%s','%s','%s','%s','%s','%s','%s')",AddBy,username,Permission.get(0),Permission.get(1),
            Permission.get(2),Permission.get(3),clsLogoAndTime.getLocalDate(),clsLogoAndTime.getTime())).executeUpdate();
    
}

public static void userDeletedUpdate(String del_up_by,String kind,int ID) throws ClassNotFoundException, SQLException
{
    ControlAllThings();
    resultSet = statement.executeQuery(String.format("select * from users where id=%d",ID));
    while(resultSet.next())
    {
        user_name=resultSet.getString("user_name");
        password=resultSet.getString("password");
        time_added=resultSet.getString("time_added");
        date_added=resultSet.getString("date_added"); 
        System.out.println(String.format("%-2s %-15s %-15s %-15% %-11s %-11s",id,added_by,user_name,password,time_added,date_added));
        connection.prepareStatement(String.format("insert into user_deleted_update(del_up_by,kind,user_name,password,"
                + "time_added,date_added) values('%s','%s','%s','%s','%s','%s')",del_up_by,kind,user_name,password,date_added,time_added)).executeUpdate();
    }
    
}

public static boolean ShowAfterAndBefor(int check)
{
    return true?check==1:false;
}
public static void deleteUser(String del_up_by,String kind,int ID) throws ClassNotFoundException, SQLException
{
    ControlAllThings();
    userDeletedUpdate( del_up_by, "delete", ID);
    connection.prepareStatement(String.format("delete from users where id=%d",ID)).executeUpdate();
    //delete from userinfo where id ='6' and name ='hellow';
}   
public static void ViewAllUsers() throws ClassNotFoundException, SQLException{
    ControlAllThings();
    System.out.println(String.format("%-2s %-15s %-15s %-15s %-11s %-11s","id","added by","user name","password","time added","date added"));
    resultSet = statement.executeQuery("select * from users");
    while(resultSet.next())
    {   id=resultSet.getString("id");
        added_by=resultSet.getString("added_by");
        user_name=resultSet.getString("user_name");
        password=resultSet.getString("password");
        time_added=resultSet.getString("time_added");        
        date_added=resultSet.getString("date_added"); 
        System.out.println(String.format("%-2s %-15s %-15s %-15s  %-11s %-11s",id,added_by,user_name,password,time_added,date_added));
    }
}
public static void ViweAllTrip() throws SQLException, ClassNotFoundException{
     ControlAllThings();
          
   System.out.println(String.format("%-2s| %-14s|  %-20s|  %-11s|  %-11s|  %-11s|   %-4s|  %-11s|  %-11s","id","added by","direction","take of date",
            "landding date","date to back"," price","time added","date added"));
    resultSet = statement.executeQuery("select * from trips");
    while(resultSet.next())
    {   id=resultSet.getString("id");
        added_by=resultSet.getString("added_by");
        direction=resultSet.getString("direction");
        take_of_date=resultSet.getString("take_of_date");
        landing_date=resultSet.getString("landing_date");
        date_to_back=resultSet.getString("date_to_back");
        price=resultSet.getFloat("price");
        time_added=resultSet.getString("time_added");        
        date_added=resultSet.getString("date_added"); 
        System.out.println(String.format("%-2s| %-14s|  %-20s |  %-11s|  %-11s  |  %-11s  |     %-4s  |     %-11s|   %-11s",id,added_by,direction,take_of_date,
      landing_date,date_to_back,price,time_added,date_added));
    }
}
public static void ViewAllPassenger() throws ClassNotFoundException, SQLException{
   ControlAllThings();
   CommonVariable("passengers");
}
public static void ViewAllReservatios() throws ClassNotFoundException, SQLException{
   ControlAllThings();
   CommonVariable("reservatios");
}
    
public static boolean CheckLoginPage(String userName,String password,String UsersInfo) throws ClassNotFoundException, SQLException
{
    ControlAllThings();
    resultSet = statement.executeQuery(String.format("select * from %s",UsersInfo));
    while(resultSet.next())
    {   String username = resultSet.getString("user_name");
        String passwordd = resultSet.getString("password");
        if(username.equals(userName) && passwordd.equals(password))
        {return true;
        }
    }
        
    return false;
}

public static void deleteTrip(int ID) throws ClassNotFoundException, SQLException{
    ControlAllThings();
    connection.prepareStatement(String.format("delete from trips where id=%d",ID)).executeUpdate();
}
public static void  addtrip(String addedBY,ArrayList<String> Permission,float price) throws SQLException, ClassNotFoundException 
{
    ControlAllThings();
    connection.prepareStatement("insert into trips(added_by ,direction, take_of_date, landing_date, date_to_back,price,date_added,time_added) "
            +String.format("values('%s','%s','%s','%s','%s','%f','%s','%s')"
            ,addedBY,Permission.get(0), Permission.get(1),Permission.get(2), Permission.get(3),
            price,clsLogoAndTime.getLocalDate(),clsLogoAndTime.getTime())).executeUpdate();
}
public static void  updatetrip(String addedBY,ArrayList<String> Permission,float price,int ID) throws SQLException, ClassNotFoundException 
{
    ControlAllThings();
    connection.prepareStatement(String.format("update reservatios set added_by='%s',direction='%s', take_of_date='%s', landing_date='%s', date_to_back='%s',"
      + "price='%s',date_added='%s',time_added='%s' where id ='%d'"
            ,addedBY,Permission.get(0), Permission.get(1),Permission.get(2), Permission.get(3),
            price,clsLogoAndTime.getLocalDate(),clsLogoAndTime.getTime()),ID).executeUpdate();
}
    
public  void setName_of_database(String name_of_database)
{
    this.name_of_database = name_of_database;
}

public void setUser_of_the_database(String user_of_the_database)
{
    this.user_of_the_database = user_of_the_database;
}

public void setPassword(String password)
{
    this.password = password;
}

private static void ControlAllThings() throws ClassNotFoundException
{
    try
    {  
        Class.forName("com.mysql.cj.jdbc.Driver");
        connection = DriverManager.getConnection(String.format("jdbc:mysql://%s/%s?user=%s&password=%s", localhost,name_of_database, user_of_the_database, dataBasepassword));
        statement = connection.createStatement();
    }
    catch (SQLException ex)
    {
        ex.printStackTrace();
    }
}

public void pe() throws ClassNotFoundException {

    // "jdbc:mysql://localhost:3306/myinfo?user=root&password=123456"
    try
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        statement = connection.createStatement();
        // add to db
        // connection.prepareStatement("insert into userinfo(name,email)
        // values('ahmed','alhr@azy')").executeUpdate();

        // delet from db
        // connection.prepareStatement("delete from userinfo where
        // email='alhr@azy'").executeUpdate();

        // update
        connection.prepareStatement("update userinfo set name='hellow' where email='alhr@azy'").executeUpdate();

        // read from database
        resultSet = statement.executeQuery("select * from userinfo");
        while (resultSet.next())
        {
            String name = resultSet.getString("name");
            String email = resultSet.getString("email");
            String id = resultSet.getString("id");
            if (name.equals("algrsan"))
            {
                name = "yahoo";
            }
            System.out.println("id=" + id + "\tname: " + name.subSequence(0, name.length()) + "\t\t" + "email:"
            + email.trim());

        }

    }
    catch (SQLException ex)
    {
        ex.printStackTrace();

    }
}


/*static public void setLocalhost(String localhost)
{
        
    if (localhost.matches("[A-Za-z0-9]:[0-9]"))
        this.localhost = localhost;

    else
    {
        String TryAgain = "0";
        while (TryAgain != "q")
        {
            System.out.println("\tYou have an error!check if you entered the port and localhost correctly");
            System.out.println(
                    "enter the localhost again and be sure to seprate between the link and the port with (:) like this --> 'link:port'");
            System.out.println("if you want to exit press q and hint enter");
            TryAgain = input.nextLine();
        }
    }
}*/
}

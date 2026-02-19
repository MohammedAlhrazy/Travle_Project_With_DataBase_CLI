
package travle_progect;

import java.util.Scanner;

public class clsVariavleOfTrip {
   
    private static String direction;
    private static String take_of_time;
    private static String landing_time;
    private static String date_to_back;
    private static float price;
    private static int cancel_tripe;
    private static Scanner input=new Scanner(System.in);
    
    
    
    public static String getDirection() {
        return direction;
    }

    public static void setDirection() {
        System.out.println("  Enter Direction ?");
        direction=input.nextLine();
    }

    public static String getTake_of_time() {
        return take_of_time;
    }

    public static void setTake_of_time() {
         System.out.println("  Enter take_of_time ?");
        take_of_time=input.nextLine();
    }

    public static String getLanding_time() {
        return landing_time;
    }

    public static void setLanding_time() {
         System.out.println("  Enter Landing Time ?");
        landing_time=input.nextLine();
    }

    public static String getDate_to_back() {
        return date_to_back;
    }

    public static void setDate_to_back() {
         System.out.println("  Enter Date To Back ?");
        date_to_back=input.nextLine();
    }

    public static float getPrice() {
        return price;
    }

    public static void setPrice() {
         System.out.println("  Enter The Price ?");
        price=input.nextFloat();
    }

    public static int getCancel_tripe() {
        return cancel_tripe;
    }

    public static void setCancel_tripe() {
         System.out.println("  Enter cancel tripe ?");
        cancel_tripe=input.nextInt();
    }
    
    
    
}

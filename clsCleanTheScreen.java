
package travle_progect;
import java.util.Scanner;

public class clsCleanTheScreen {
    private static Scanner input=new Scanner(System.in);
    
    private static void PressAnyKey(){
        System.out.println("\n  Press Any Key To Back To The Main Menu .....");
        input.next();
    }
    
    public static void CleanTheScreen(){
        PressAnyKey(); 
        for(int i=0;i<15;i++)
        {
            System.out.println("\n\n");
        }
        System.out.flush();
  }  
    public static void CleanTheScreenWithOutPress(){ 
        for(int i=0;i<15;i++)
        {
            System.out.println("\n\n");
        }
        System.out.flush();
  }  
}

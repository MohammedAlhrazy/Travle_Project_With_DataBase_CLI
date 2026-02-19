package travle_progect;


import java.util.Scanner;


public class clsPerson {
    
    protected Scanner input=new Scanner(System.in);
    private String firstName;
    private String laststName;
    private int NumberOfIdCard;
    private String phoneNumber;
    private String address;
    private String workIn;
    private String Direction;

    public clsPerson() {
       
    }
    
    public String getDirection() {
        return Direction;
    }

    public void setDirection() {
        System.out.println(" Enter the Direction:");
        Direction=input.nextLine();
    }


    public String getFirstName() {
        return firstName;
    }

    public void setFirstName() {
        System.out.println(" Enter the first Name:");
        firstName=input.nextLine();
    }

    public String getLaststName() {
        return laststName;
    }

    public void setLaststName() {
        System.out.println(" Enter the lastst Name:");
        laststName=input.nextLine();
    }

    
    public void setNumberOfIdCard() {
        System.out.println(" Enter the Number Of Id Card:");
        NumberOfIdCard=input.nextInt();
        if(!(NumberOfIdCard >=11111)){
            System.out.println("Invaled card number.it should be greater or equal 11 numbers.");
            setNumberOfIdCard();}
    }

    public int getNumberOfIdCard() {
        return NumberOfIdCard;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber() {
        System.out.println(" Enter the Phone numer and it should start with + and code of your country:");
        phoneNumber=input.nextLine();
        if (phoneNumber.startsWith("+"))
            System.out.println();
        else
        {    System.out.println("Wrong you can not enter the number with out of the code of the countery");
             setPhoneNumber();
        }
    }

    public String getAddress() {
        return address;
    }

    public void setAddress() {
        System.out.println(" Enter The Address:");
        address=input.nextLine();
    }

    public String getWorkIn() {
        return workIn;
    }

    public void setWorkIn() {
        System.out.println(" Enter Position Of Work :");
        workIn=input.nextLine();
    }

    
    

    public void PrintAllInfo() {
        System.out.println("=======================================================================");
        System.out.println( " firstName=" + firstName + "\n laststName=" + laststName + "\n NumberOfIdCard=" + NumberOfIdCard + "\n phoneNumber=" + phoneNumber
        +"\nDirection="+Direction);
    }
    
    
    
}

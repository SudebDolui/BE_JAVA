/* */

import java.util.Scanner;

import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.ExpressionUrlAuthorizationConfigurer;

public class App {

    /*
     * System.in - Not easy
     * System.console - Easy but not supported in IDE
     * Command Line Arguments - Commonly used.
     * Scanner - common and easy
     */

    /*
    public static void main(String[] args) throws Exception {

        int currentYear = 2025;
        String userDateOfBirth = "1999";

        int dateOfBirth = Integer.parseInt(userDateOfBirth);

        // System.out.println("Age = "+(currentYear - dateOfBirth));
        
        // try {
        //     System.out.println(getInputFromConsole(currentYear));
        // } catch(NullPointerException exceptionMsg) {
        //     System.out.println("Exception"+ exceptionMsg);
        //     System.out.println(getInputFromScanner(currentYear));
        // }
        // System.out.println(getInputFromScanner(currentYear));

        getFiveInputFromScanner();

    }

    public static String getInputFromConsole(int currentYear) {
        String name = System.console().readLine("Hi, What's your name?");
        System.out.println("Hi "+name+", Thanks for telling me your name");

        String userDateOfBirth = System.console().readLine("What year were you born in?");

        return "Your age is"+(currentYear - Integer.parseInt(userDateOfBirth))+" years";
    }

    public static String getInputFromScanner(int currentYear) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Hi, What's your name?");
        String name = scanner.nextLine();
        System.out.println("Hi "+name+", Thanks for telling me your name");
        System.out.println("What year were you born in?");
        // String userDateOfBirth = scanner.nextLine(); 
        
        boolean validYear = false;
        int age = 0;
        do { 
            System.out.println("Enter a year of birth >= "+(currentYear - 125)+" and <= "+(currentYear));
            // String dob = scanner.nextLine();
            // if(checkData(currentYear, dob) != -1 ){
            //     validYear = true;
            //     age = currentYear - Integer.parseInt(dob);
            // }
            try {
                age = checkData(currentYear, scanner.nextLine());
                validYear = age <= 0 ? false : true;
            } catch (NumberFormatException badUserData) {
                System.err.println("Character not allowed!!! Try Again.");
            }
        } while (!validYear);


        return "Your age is "+age+" years";
    }

    public static int checkData(int currentYear, String dateOfBirth){
        int dob = Integer.parseInt(dateOfBirth);
        int minimumYear = currentYear - 125;
        if((dob < minimumYear) || (dob > currentYear)) {
            return -1;
        }

        return (currentYear - dob);
    }

    public static void getFiveInputFromScanner() {
        Scanner scanner = new Scanner(System.in);

        int counter = 1;
        int sum = 0;

        while(counter <= 5) {
            System.out.println("Enter number #"+ counter + ":");
            String input = scanner.nextLine();
            try {
                int parsedInput = Integer.parseInt(input);
                sum += parsedInput;
                counter++;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number");
            }
        }
        
        System.out.println("The sum of the 5 numbers = " + sum);
    
    }
    */

}

public class App {
    public static void main(String[] args) throws Exception {
        int val = 3;
        displayValue(val);
        System.out.println("In a year March month belongs to "+getQuarter("March"));
        System.out.println("In a year aUgusT month belongs to "+getQuarter("aUgusT"));
        System.out.println("In a year Mar month belongs to "+getQuarter("Mar"));
    }

    public static void displayValue(int value) {
        switch(value) {
            case 1:
                System.out.println("Entered Value is One");
                break;
            case 2:
                System.out.println("Entered Value is Two");
                break;
            case 3: case 4: case 5:
                System.out.println("Entered Value is Three or Four or Five");
                System.out.println("Input is " + value);
                break;
            default:
                System.out.println("Invalid Value");
                break;
        }
    }

    public static String getQuarter(String month) {
        // switch (month.toLowerCase()) {
        //     case "january": case "february": case "march": 
        //         return "1st Quarter.";
        //     case "april": case "may": case "june": 
        //         return "2nd Quarter.";
        //     case "july": case "august": case "september": 
        //         return "3rd Quarter.";
        //     case "october": case "november": case "december":
        //         return "4th Quarter.";
        //     default:
        //         return "Doesnt Exist";
        // }

        switch (month.toLowerCase()) {
            case "january", "february", "march": 
                return "1st Quarter.";
            case "april", "may", "june": 
                return "2nd Quarter.";
            case "july", "august", "september": 
                return "3rd Quarter.";
            case "october", "november", "december":
                return "4th Quarter.";
            default:
                return "Doesnt Exist";
        }
    }

}
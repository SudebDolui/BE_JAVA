public class App {
    public static void main(String[] args) throws Exception {
        displayValue(3);
        System.out.println("In a year March month belongs to "+getQuarter("March"));
        System.out.println("In a year aUgusT month belongs to "+getQuarter("aUgusT"));
        System.out.println("In a year Mar month belongs to "+getQuarter("Mar"));
    }

    public static void displayValue(int value) {
        switch(value) {
            case 1 -> System.out.println("Entered Value is One");
            case 2 -> System.out.println("Entered Value is Two");
            case 3, 4, 5 -> {
                System.out.println("Entered Value is Three or Four or Five");
                System.out.println("Input is " + value);
            }
            default -> System.out.println("Invalid Value");
        }
    }

    public static String getQuarter(String month) {
        return switch (month.toLowerCase()) {
            case "january", "february", "march" -> "1st Quarter.";
            case "april", "may", "june" -> "2nd Quarter.";
            case "july", "august", "september" -> "3rd Quarter.";
            case "october", "november", "december" -> "4th Quarter.";
            default -> {
                String badResponse = month+" doesnt Exist";
                yield badResponse;
            }
        };
    }
}

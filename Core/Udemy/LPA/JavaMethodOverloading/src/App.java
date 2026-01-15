public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("5 ft, 8in = " + convertToCentimeters(5, 8) + " cm");
        System.out.println("68in = " + convertToCentimeters(68) + " cm");
    }

    public static double convertToCentimeters(int inches) {
        return inches * 2.54;
    }

    public static double convertToCentimeters(int foot, int inches) {
        // return ((foot*12)+inches)*2.54;
        int footToInches = foot * 12;
        int totalInches = footToInches + inches;
        double result = convertToCentimeters(totalInches);
        return result;
    } 
}

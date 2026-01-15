public class App {
    public static void main(String[] args) throws Exception {
        // checkWhile();
        // System.out.println("Is Number 707 Palindrome: " + isPalindrome(707));
        // System.out.println("Is Number -1221 Palindrome: " + isPalindrome(-1221));
        // System.out.println("Is Number 11 Palindrome: " + isPalindrome(11));
        // System.out.println("Is Number 10 Palindrome: " + isPalindrome(10));
        System.out.println("Sum of First And LastDigit is: " + sumFirstAndLastDigit(10));
        // System.out.println("Sum of First And LastDigit is: " + sumFirstAndLastDigit(10));
    }

    public static void checkWhile() {
        int i = 0;

        while(i < 5) {
            System.out.println("Value of I "+i);
            i++;
        }

        i=0;
        while(true) {
            if(i > 5) break;
            System.out.println("Value of I when using break "+i);
            i++;
        }

        i=0;
        while(i < 50) {
            i+=5;
            if(i%25 == 0) continue;
            System.out.println("Value of I when using continue "+i);
        }
    }

    public static boolean isPalindrome(int number) {
        number = number >= 0 ? number : -number;
        int actualNumber = number;
        int reverseNumber = 0;
        
        while(number != 0) {
            int lastDigit = (number%10);
            number = number/10;
            reverseNumber = (reverseNumber*10)+lastDigit;
        }

        System.out.println("Actual Number: " + actualNumber + " Reverse Number: " + reverseNumber);

        return (actualNumber == reverseNumber);
    }

    public static int sumFirstAndLastDigit(int number) {
        if(number < 0) {
            return -1;
        }
        
        int sum = number%10;
        // while(number>=0) {
        //     int prevVal = number;
        //     number = number/10;
        //     if(number == 0) {
        //         System.out.println(prevVal);

        //         sum += prevVal;
        //         break;
        //     }
        // };

        while(number >= 10) {
            number /= 10;
        }
        
        return sum+number;
    }

}

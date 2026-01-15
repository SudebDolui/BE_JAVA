public class App {
    public static void main(String[] args) throws Exception {
        // checkFor();
        // System.out.println("Sum Of odds in range 1 to 100 is " + sumOdd(1, 100));
        // System.out.println("Sum Of odds in range -1 to 100 is " + sumOdd(-1, 100));
        // System.out.println("Sum Of odds in range 100 to 100 is " + sumOdd(100, 100));
        // System.out.println("Sum Of odds in range 13 to 13 is " + sumOdd(13, 13));
        // System.out.println("Sum Of odds in range 100 to -100 is " + sumOdd(100, -100));
        // System.out.println("Sum Of odds in range 100 to 1000 is " + sumOdd(100, 1000));
        System.out.println("Shared Digit for 123 and 4521 " + hasSharedDigit(123, 4521));
        System.out.println("Shared Digit for 23 and 42 " + hasSharedDigit(23, 42));
    }

    public static void checkFor() {
        for(int i = 0; i < 6; i++) {
            System.out.println(i);
        }

        for(int i = 0, j=10; i < 6; i++, j--) {
            System.out.println("I is " + i +" J is "+j);
        }

        for(int i = 0, j=10; true ; i++, j--) {
            if(i>5 || j < 5) {
                System.out.println("Broke the loop from value of I is " + i +" and J is "+j);
                break;
            }

            System.out.println("Using break I is " + i +" J is "+j);
        }

        for(int i = 0, j=10; i < 5 ; i++, j--) {
            if(i == 3 || j == 7) {
                System.out.println("Skipped from value of I is " + i +" and J is "+j);
                continue;
            }

            System.out.println("Using Continue I is " + i +" J is "+j);
        }
    }

    public static boolean isOdd(int number) {
        if(number > 0 && (number %2 != 0)) {
           return true;
        }
        return false;
    }
    
    public static int sumOdd(int start, int end) {
        if(start < 0 || end < 0 || end < start) return -1;
        
        int sum = 0;
        for(; start <= end; start++) {
            if(isOdd(start)) sum += start;
        }

        return sum;
    }

    public static boolean hasSharedDigit (int num1, int num2) {
        if(num1<10 || num2<10 || num1>99 || num2>99) {
            return false;
        }
        
        boolean sharedDigit = false;
        
        for(int i = num1; i != 0; i /= 10) {
            int num1Digit = i%10;
            
            for(int j = num2; j != 0; j /= 10) {
                int num2Digit = j%10;

                System.out.println("num1Digit: " + num1Digit + " num2Digit: " + num2Digit +" i: "+i+" j: "+j);
                if(num1Digit == num2Digit) {
                    sharedDigit = true;
                    break;
                }
            }
            
            if(sharedDigit) {
                break;
            }
        }
        
        return sharedDigit;
    }

}

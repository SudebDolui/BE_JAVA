public class App {
    public static void main(String[] args) throws Exception {
        // numberToWords(0);
        // numberToWords(4);
        // numberToWords(-1);
        // numberToWords(123);
        // numberToWords(100);

        getDigitCount(0);
        getDigitCount(1234);

        System.out.println(canPack(1, 0, 4));// false
        System.out.println(canPack(2, 1, 5)); // true
        System.out.println(canPack(2, 7, 18)); // false
        System.out.println(canPack(1, 5, 8)); // true
        System.out.println(canPack(2, 0, 8)); // false
        System.out.println(canPack(0, 5, 6)); // false
        System.out.println(canPack(2, 10, 18)); // true
        System.out.println(canPack(2, 10, 19)); // true
    }

    public static void numberToWords (int number) {
        if(number < 0) {
            System.out.println("Invalid Value");
            return;
        }
        
        int reversedNumber = reverse(number);
        int numberOfZeroes = getDigitCount(number) - getDigitCount(reversedNumber);

        if(number == 0) {
            numberOfZeroes = 1;
        }
        
        while(reversedNumber != 0) {
            int digit = reversedNumber % 10;
            reversedNumber /= 10;
            System.out.println(digit +" "+ number + " " + reversedNumber);
            switch(digit){
                case 0:
                    System.out.println("Zero");
                    break;
                case 1:
                    System.out.println("One");
                    break;
                case 2:
                    System.out.println("Two");
                    break;
                case 3:
                    System.out.println("Three");
                    break;
                case 4:
                    System.out.println("Four");
                    break;
                case 5:
                    System.out.println("Five");
                    break;
                case 6:
                    System.out.println("Six");
                    break;
                case 7:
                    System.out.println("Seven");
                    break;
                case 8:
                    System.out.println("Eight");
                    break;
                case 9:
                    System.out.println("Nine");
                    break;
                default:
                    System.out.println("Invalid Value");
                    break;
            }
        }
        
        while(numberOfZeroes != 0) {
            numberOfZeroes--;
            System.out.println("Zero");
        }
    }
    
    public static int reverse (int number) {
        int reverseNumber = 0;
        while(number != 0) {
            reverseNumber = (reverseNumber * 10) + (number % 10);
            number /= 10;
        }
        
        return reverseNumber;
    }
    
    public static int getDigitCount (int number) {
        if(number < 0) {
            return -1;
        }
        
        int count = number == 0 ? 1 : 0;
        while(number != 0) {
            count++;
            number /= 10;
        }
        
        return count;
    }

    public static boolean canPack(int bigCount, int smallCount, int goal) {
        final int BIGPACK = 5;
        final int SMALLPACK = 1;

        int totalBigPack = bigCount*BIGPACK;
    
        int requiredBigPack = goal/BIGPACK;
        int requiredSmallPack = goal - (totalBigPack);
        
        if(bigCount >= requiredBigPack) {
            requiredSmallPack = goal - (requiredBigPack*BIGPACK);
        }
        
        System.out.println("Total Big Packs: "+totalBigPack+" requiredBigPack: "+requiredBigPack+" Total Small Packs: "+totalSmallPack+" requiredSmallPack: "+requiredSmallPack+" Goal: "+goal);

        return (
                (requiredSmallPack <= smallCount && requiredBigPack <= bigCount) || 
                (requiredSmallPack <= smallCount && requiredBigPack >= bigCount)
                );
    }

}

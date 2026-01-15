public class App {
    public static void main(String[] args) throws Exception {
        checkDOWhile();
    }

    public static void checkDOWhile() {
        int i = 0;
        boolean isReady = false;

        do {
            if(i > 5) break;
            System.out.println("Value of I "+i);
            i++;
            isReady = i>0;
        } while(isReady);
    }
}

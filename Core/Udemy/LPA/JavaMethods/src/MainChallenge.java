public class MainChallenge {
    public static void main(String[] args) throws Exception {
        int highScorePosition = calculateHighScorePosition(1500);
        displayHighScorePosition("Tim", highScorePosition);
        
        highScorePosition = calculateHighScorePosition(1000);
        displayHighScorePosition("Bob", highScorePosition);
        
        highScorePosition = calculateHighScorePosition(500);
        displayHighScorePosition("Percy", highScorePosition);

        highScorePosition = calculateHighScorePosition(100);
        displayHighScorePosition("Gilbert", highScorePosition);
        
        highScorePosition = calculateHighScorePosition(25);
        displayHighScorePosition("James", highScorePosition);
    }

    public static void displayHighScorePosition(String name, int position) {
        System.out.println(name+" managed to get into position " + position + " on the high score list");
    }

    public static int calculateHighScorePosition(int playerScore) {
        if(playerScore >= 1000) {
            return 1;
        } else if (playerScore >= 500 && playerScore < 1000) {
            return 2;
        } else if (playerScore >= 100 && playerScore < 500) {
            return 3;
        } else {
            return 4;
        }
    }

    // public static void calculateHighScorePosition(int playerScore) {
    //     int playerPostion = 4;
    //     if(playerScore >= 1000) {
    //         playerPostion = 1;
    //     } else if (playerScore >= 500 && playerScore < 1000) {
    //         playerPostion = 2;
    //     } else if (playerScore >= 100 && playerScore < 500) {
    //         playerPostion = 3;
    //     }

    //     displayHighScorePosition("Tim", playerPostion);
    // }
}

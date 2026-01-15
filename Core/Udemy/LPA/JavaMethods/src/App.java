public class App {
    public static void main(String[] args) throws Exception {
        // boolean gameOver = true;
        // int score = 800;
        // int levelCompleted = 5;
        // int bonus = 100;

        // int finalScore = score;

        // if(gameOver == true) {
        //     finalScore += 1000;
        //     finalScore += (levelCompleted * bonus);
        //     System.out.println("Your final score was " + finalScore);
        // }

        // score = 10000;
        // levelCompleted = 8;
        // bonus = 200;

        // finalScore = score;

        // if(gameOver) {
        //     finalScore += (levelCompleted * bonus);
        //     System.out.println("Your final score was " + finalScore);
        // }

        calculateScore(true, 800, 5, 100);
        calculateScore(true, 1000, 8, 200);

        boolean gameOver = true;
        int score = 10000;
        int levelCompleted = 8;
        int bonus = 200;

        calculateScore(gameOver, score, levelCompleted, bonus);
    }

    public static void calculateScore(boolean isGameOver, int score, int levelCompleted, int bonus) {
        // boolean isGameOvergameOver = isGameOver;
        // int score = score;
        // int levelCompleted = levelCompleted;
        // int bonus = bonus;

        int finalScore = score;

        if(isGameOver) {
            finalScore += 1000;
            finalScore += (levelCompleted * bonus);
            System.out.println("Your final score was " + finalScore);
        }
    }
}

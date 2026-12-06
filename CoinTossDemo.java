
import java.util.Random;

class Coin {
    private String sideUp;
    private Random random;

    // Constructor
    public Coin() {
        random = new Random();
        toss();
    }

    // Toss the coin
    public void toss() {
        int number = random.nextInt(2);

        if (number == 0) {
            sideUp = "Heads";
        } else {
            sideUp = "Tails";
        }
    }

    // Return the side facing up
    public String getSideUp() {
        return sideUp;
    }
}

public class CoinTossDemo {
    public static void main(String[] args) {

        Coin coin = new Coin();

        int heads = 0;
        int tails = 0;

        // Display initial side
        System.out.println("Initial side: " +
                           coin.getSideUp());

        // Toss the coin 20 times
        System.out.println("\nTossing the coin:");

        for (int i = 1; i <= 20; i++) {
            coin.toss();

            System.out.println("Toss " + i + ": " +
                               coin.getSideUp());

            if (coin.getSideUp().equals("Heads")) {
                heads++;
            } else {
                tails++;
            }
        }

        // Display results
        System.out.println("\nFinal Results");
        System.out.println("Number of Heads: " + heads);
        System.out.println("Number of Tails: " + tails);
    }
}

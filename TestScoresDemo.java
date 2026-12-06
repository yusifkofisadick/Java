
    
import java.util.Scanner;

class TestScores {
    private double score1;
    private double score2;
    private double score3;

    // Constructor
    public TestScores(double s1, double s2, double s3) {
        score1 = s1;
        score2 = s2;
        score3 = s3;
    }

    // Mutator methods
    public void setScore1(double s1) {
        score1 = s1;
    }

    public void setScore2(double s2) {
        score2 = s2;
    }

    public void setScore3(double s3) {
        score3 = s3;
    }

    // Accessor methods
    public double getScore1() {
        return score1;
    }

    public double getScore2() {
        return score2;
    }

    public double getScore3() {
        return score3;
    }

    // Calculate average
    public double getAverage() {
        return (score1 + score2 + score3) / 3;
    }
}

public class TestScoresDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first test score: ");
        double first = input.nextDouble();

        System.out.print("Enter second test score: ");
        double second = input.nextDouble();

        System.out.print("Enter third test score: ");
        double third = input.nextDouble();

        // Create TestScores object
        TestScores student = new TestScores(first, second, third);

        System.out.println("\nTest Scores");
        System.out.println("First score: " + student.getScore1());
        System.out.println("Second score: " + student.getScore2());
        System.out.println("Third score: " + student.getScore3());

        System.out.println("Average score: " +
                           student.getAverage());

        input.close();
    }
}


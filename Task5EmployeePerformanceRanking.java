import java.util.Scanner;

public class Task5EmployeePerformanceRanking {
    public static Integer findSecondHighest(int[] scores) {
        if (scores == null || scores.length < 2) {
            return null;
        }

        Integer highest = null;
        Integer secondHighest = null;

        for (int score : scores) {
            if (highest == null || score > highest) {
                secondHighest = highest;
                highest = score;
            } else if (score < highest && (secondHighest == null || score > secondHighest)) {
                secondHighest = score;
            }
        }

        return secondHighest;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of employee scores: ");
        int n = scanner.nextInt();

        int[] scores = new int[n];
        System.out.println("Enter " + n + " employee scores:");
        for (int i = 0; i < n; i++) {
            scores[i] = scanner.nextInt();
        }

        Integer secondHighest = findSecondHighest(scores);
        if (secondHighest == null) {
            System.out.println("No second distinct highest score exists");
        } else {
            System.out.println("Second Highest Score: " + secondHighest);
        }

        scanner.close();
    }
}

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Task3TransactionTargetFinder {
    public static int[] findPair(int[] transactions, int target) {
        Map<Integer, Integer> visited = new HashMap<>();

        for (int i = 0; i < transactions.length; i++) {
            int complement = target - transactions[i];

            if (visited.containsKey(complement)) {
                int firstIndex = visited.get(complement);
                return new int[] { firstIndex, i };
            }

            visited.put(transitionsValue(transactions[i]), i);
        }

        return null;
    }

    private static int transitionsValue(int value) {
        return value;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of transactions: ");
        int n = scanner.nextInt();

        int[] transactions = new int[n];
        System.out.println("Enter " + n + " transaction amounts:");
        for (int i = 0; i < n; i++) {
            transactions[i] = scanner.nextInt();
        }

        System.out.print("Enter target amount: ");
        int target = scanner.nextInt();

        int[] pair = findPair(transactions, target);
        if (pair == null) {
            System.out.println("No matching transactions");
        } else {
            int firstIndex = pair[0];
            int secondIndex = pair[1];
            System.out.println("Matching transactions: "
                    + transactions[firstIndex] + " and " + transactions[secondIndex]);
            System.out.println("Indices: " + firstIndex + " and " + secondIndex);
        }

        scanner.close();
    }
}

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Task2DuplicateOrderIds {
    public static Set<Integer> findDuplicates(int[] orderIds) {
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new LinkedHashSet<>();

        for (int orderId : orderIds) {
            if (!seen.add(orderId)) {
                duplicates.add(orderId);
            }
        }

        return duplicates;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of order IDs: ");
        int n = scanner.nextInt();

        int[] orderIds = new int[n];
        System.out.println("Enter " + n + " order IDs:");
        for (int i = 0; i < n; i++) {
            orderIds[i] = scanner.nextInt();
        }

        Set<Integer> duplicates = findDuplicates(orderIds);

        if (duplicates.isEmpty()) {
            System.out.println("No duplicate order IDs found");
        } else {
            System.out.println("Duplicate order IDs: " + duplicates);
        }

        scanner.close();
    }
}

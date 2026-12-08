import java.util.Arrays;
import java.util.Scanner;

public class Task1PatientIdSearch {
    public static int binarySearch(int[] patientIds, int target) {
        int left = 0;
        int right = patientIds.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (patientIds[mid] == target) {
                return mid;
            }

            if (patientIds[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of patient IDs: ");
        int n = scanner.nextInt();

        int[] patientIds = new int[n];
        System.out.println("Enter " + n + " patient IDs:");
        for (int i = 0; i < n; i++) {
            patientIds[i] = scanner.nextInt();
        }

        Arrays.sort(patientIds);

        System.out.print("Enter patient ID to search: ");
        int target = scanner.nextInt();

        int index = binarySearch(patientIds, target);
        if (index >= 0) {
            System.out.println("Patient ID exists at index: " + index);
        } else {
            System.out.println("Patient ID does not exist");
        }

        scanner.close();
    }
}

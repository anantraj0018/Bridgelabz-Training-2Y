import java.util.*;

public class FindFirstAndLastPositionOfElementInSortedArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int tar = sc.nextInt();

        int first = -1;
        int last = -1;

        // First position
        int st = 0;
        int end = n - 1;

        while (st <= end) {
            int mid = st + (end - st) / 2;

            if (arr[mid] == tar) {
                first = mid;
                end = mid - 1;
            }
            else if (arr[mid] < tar) {
                st = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }

        // Last position
        st = 0;
        end = n - 1;

        while (st <= end) {
            int mid = st + (end - st) / 2;

            if (arr[mid] == tar) {
                last = mid;
                st = mid + 1;
            }
            else if (arr[mid] < tar) {
                st = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }

        System.out.println(first + " " + last);
    }
}

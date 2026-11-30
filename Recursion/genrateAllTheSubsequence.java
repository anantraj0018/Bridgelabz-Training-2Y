
import java.util.*;
public class genrateAllTheSubsequence {
    static void subsequence(int arr[], int index, ArrayList<Integer> list,
                            int sum, int target) { 
        if (index == arr.length) {
            if (sum == target) {
                System.out.println(list);
            }
            return;
        }
        list.add(arr[index]);
        subsequence(arr, index + 1, list, sum + arr[index], target);
        list.remove(list.size() - 1);

        subsequence(arr, index + 1, list, sum, target);
    }
    public static void main(String[] args) {
        int arr[] = {1, 2, 1};
        int target = 2;
        subsequence(arr, 0, new ArrayList<>(), 0, target);
    }
}


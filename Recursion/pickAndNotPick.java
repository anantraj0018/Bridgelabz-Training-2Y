import java.util.*;

public class pickAndNotPick {

    public static void generateSubsequences(int[] arr, int index, ArrayList<Integer> output) {

        if (index >= arr.length) {
            for (int i = 0; i < output.size(); i++) {
                System.out.print(output.get(i) + " ");
            }
            System.out.println();
            return;
        }

       
        output.add(arr[index]);
        generateSubsequences(arr, index + 1, output);

        
        output.remove(output.size() - 1);
        generateSubsequences(arr, index + 1, output);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        ArrayList<Integer> output = new ArrayList<>();

        generateSubsequences(arr, 0, output);

        sc.close();
    }
}

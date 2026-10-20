import java.util.*;
public class findMaximumElementInArray {
    public static int findMax(int arr[],int n){
        if(n==1){
            return arr[0];
        }
        int max=findMax(arr,n-1);
        if(max>arr[n-1]){
            return max;
        }
        else{
            return arr[n-1];
        }
    }
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int arr[]=new int[n];
    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }
    System.out.println(findMax(arr,n));
}

    }
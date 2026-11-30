import java.util.Scanner;
public class countOccurance{
    public static int countOccurance(int arr[],int n,int tar){
        if(n==0){
            return 0;
        }
        if(arr[n-1]==tar){
            return 1+countOccurance(arr,n-1,tar);
        }
        else{
        return countOccurance(arr,n-1,tar);
        }
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int [n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int tar=sc.nextInt();
        System.out.println(countOccurance(arr,n,tar));


    }
}
import java.util.Scanner;

public class linearSearch{
    public static int linearSearch(int arr[],int n,int key){
        if(n==0){
            return -1;
        }
        if(arr[n-1]==key){
            return n-1;
        }
        else{
        return linearSearch(arr,n-1,key);
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int key=sc.nextInt();
        System.out.println(linearSearch(arr,n,key));
    }
}
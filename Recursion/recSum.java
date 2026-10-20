import java.util.*;
public class recSum
{
    public static int recSum(int n){
        if(n<=1){
            return n;
        }
        return n+recSum(n-1);
    }
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println(recSum(n));
	}
}

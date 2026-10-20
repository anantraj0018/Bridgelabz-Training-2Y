import java.util.Scanner;
public class reverseOfString{
     public static String revOfString(String str){
        if(str.length()==0){
            return str;
        }
        return str.charAt(str.length()-1)+revOfString(str.substring(0,str.length()-1));
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        System.out.println(revOfString(str));
    }
    
}

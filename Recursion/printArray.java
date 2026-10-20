public class printArray
{
    public static void printArr(int[] arr,int index){
        if(index==arr.length){
            return;
        }
        System.out.println(arr[index]+" ");
        printArr(arr,index+1);
    }
	public static void main(String[] args) {
		int arr[]={20,30,40,50,60};
		printArr(arr,0);
	}
}
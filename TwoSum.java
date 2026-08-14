
import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    String str=sc.nextLine();
	    String[] split=str.split(" ");
	    int[] arr=new int[split.length];
	    for(int i=0;i<split.length;i++){
	        arr[i]=Integer.parseInt(split[i]);
	    }
	    int target=sc.nextInt();
	   int left=0,right=arr.length-1;
	    while(left<right){
	        int sum=0;
	        sum=arr[left]+arr[right];
	        if(sum==target){
	            System.out.print("true");
	            return;
	        }
	        else if(sum<target){
	            left++;
	        }
	        else{
	            right--;
	        }
	    }
	    System.out.print("false");
	}
	    
}

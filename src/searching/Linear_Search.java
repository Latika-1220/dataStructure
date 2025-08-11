package searching;
import java.util.Scanner;
public class Linear_Search {	
	public static int linearsearch(int[] arr,int target) {
		for(int i=0;i<arr.length;i++) {
			if (arr[i]==target) {
				return i;
			}
		}
		return -1;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size:");
		int size=sc.nextInt();
		int[] arr=new int[size];
		System.out.println("Enter the element:");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.print("Enter the target");
		int target=sc.nextInt();
		int index=linearsearch(arr,target);
		if(index !=-1) {
			System.out.println("index"+" "+index);
		}
		else {
			System.out.println("element not found");
		}
	}

}

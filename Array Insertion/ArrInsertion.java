import java.util.*;
import java.util.Scanner;

public class ArrInsertion{
	public static void main(String[] args){
		
		int []arr=new int[10];
		int size=5;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 5 numbers: ");
		for(int j=0;j<size;j++){
			arr[j]=sc.nextInt();
		}
		System.out.println("Output");
		for(int i=0;i<size;i++){
			System.out.println(arr[i]);
		}
		System.out.println("Enter the index: ");
		int ind = sc.nextInt();
		
		System.out.println("Enter the element: "); 
		int ele = sc.nextInt();
		
		size++;
		
		for(int k=size;k>=ind;k--){
			arr[k]=arr[k-1];
		}arr[ind] = ele;
		for(int i=0;i<size;i++){
			System.out.println(arr[i]);
		}
	}
}
import java.util.*;
import java.util.Scanner;

public class ArrayUI{
	public static void main(String[] args){
		int[] arr=new int[5];
		int size=5;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 5 numbers: ");
		for(int j=0;j<size;j++){
			arr[j]=sc.nextInt();
		}
		for(int i=0;i<size;i++){
			System.out.print(arr[i]);
		}
	}
}
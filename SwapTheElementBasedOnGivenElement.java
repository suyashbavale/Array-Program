package ArrayProgram;

import java.util.Scanner;

public class SwapTheElementBasedOnGivenElement {
	/*
	 * //Q.design a method to swap array element from the given position or the give index 
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 Scanner s=new Scanner(System.in);
			int[]arr= {10,20,30,40,50,60,70,80,90};
			 System.out.println("enter the 1 index");
			 int a=s.nextInt();
			 System.out.println("enter the 2 index");
			int b=s.nextInt();
			
			int temp=arr[a];
			arr[a]=arr[b];
			arr[b]=temp;
			
			for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
			}
	}

}

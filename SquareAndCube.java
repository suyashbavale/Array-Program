package ArrayProgram;

import java.util.Scanner;

public class SquareAndCube {
	 //Q.wajp to print the square and cube of the element of the array
	public static void main(String[] args) {
		// TODO Auto-generated method stub

 Scanner s=new Scanner(System.in);
		 
		 System.out.println("Enter the size of array");
		 int size=s.nextInt();
		 
		 int[]arr=new int[(size)];
			System.out.println("enter the element ");
			for(int i=0;i<arr.length;i++) {
				arr[i]=s.nextInt();
				System.out.println("the square "+arr[i]*arr[i]);
				System.out.println(" the cube "+arr[i]*arr[i]*arr[i]);
			}
	}

}

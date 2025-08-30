package ArrayProgram;

import java.util.Scanner;

public class ReadArrayElementFromUser {
	/* Q.write a java program to read array element in the user and print them*/
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 Scanner s=new Scanner(System.in);
		 
		 System.out.println("Enter the size of array");
		 int size=s.nextInt();
		 
		 int[]arr=new int[(size)];
			System.out.println("enter the element ");
			for(int i=0;i<arr.length;i++) {

                arr[i]=s.nextInt();
                
			}
			for(int j=0;j<arr.length;j++) {
			System.out.println(arr[j]);
			}
	 }

}

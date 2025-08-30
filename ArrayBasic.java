package ArrayProgram;

import java.util.Scanner;

/**@author suyashbavale
  * Arrays programs */ 



public class ArrayBasic {

	
	public static void main(String[] args) {

		//test1();		
		//test2();
		//test3();
		//test4();
		//test5();
		//test6();
		test7();
	}
	//wajp to create the tode array and add the array element and print the array element

	public static void test1() {
	   
		Scanner s=new Scanner(System.in);
		System.out.println("enter the size of row");
		int row=s.nextInt();
		System.out.println("enter the size of colume");
		int col=s.nextInt();
		
		int[][]a=new int[row][col];
		
		System.out.println("Enter the element");
		
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
		
				a[i][j]=s.nextInt();
			}
		}
		
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				System.out.println(a[i][j]);
			}
			System.out.println();
		}
	}
	//wajp to print the all the even element in the tode array
	public static void test2() {
		Scanner s=new Scanner(System.in);
		System.out.println("enter the size of row");
		int row=s.nextInt();
		System.out.println("enter the size of colume");
		int col=s.nextInt();
		
		int[][]a=new int[row][col];
		
		System.out.println("Enter the element");
		
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
		
				a[i][j]=s.nextInt();
			}
		}
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				if(a[i][j]%2==0) {
				System.out.println(a[i][j]);
			}
				}
			System.out.println();
		}
	}
	
	public static void test3() {
		Scanner s=new Scanner(System.in);
		System.out.println("enter the size of row");
		int row=s.nextInt();
		System.out.println("enter the size of colume");
		int col=s.nextInt();
		
		int[][]a=new int[row][col];
		
		System.out.println("Enter the element");
		
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
		
				a[i][j]=s.nextInt();
			}
		}
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				if(a[i]==a[j]) {
				System.out.println(a[i][j]);
			}
				}
		}
	}
	public static void test4() {
		Scanner s=new Scanner(System.in);
		System.out.println("enter the size of row");
		int row=s.nextInt();
		System.out.println("enter the size of colume");
		int col=s.nextInt();
		
		int[][]a=new int[row][col];
		
		System.out.println("Enter the element");
		
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
		
				a[i][j]=s.nextInt();
			}
		}
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
			
				System.out.println(a[j][i]);
			
				}
		}
	}
	
	//wajp to perform the sum of the two array element and store inside the third array
	public static void test5() {
		Scanner s=new Scanner(System.in);
		System.out.println("enter the size of row");
		int row=s.nextInt();
		System.out.println("enter the size of colume");
		int col=s.nextInt();
		
		int[][]a=new int[row][col];
		
		System.out.println("Enter the element");
		
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
		
				a[i][j]=s.nextInt();
			}
		}
		
		System.out.println("enter the size of 2 row");
		int row2=s.nextInt();
		System.out.println("enter the size of 2 colume");
		int col2=s.nextInt();
		
		int[][]b=new int[row2][col2];
		
		System.out.println("Enter the element in 2 array");
		
		for(int i=0;i<b.length;i++) {
			for(int j=0;j<b[i].length;j++) {
		
				b[i][j]=s.nextInt();
			}
		}
		
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
			
				System.out.println(a[i][j]+b[i][j]);
					}
		}
	}
	
	//wajp to perform sum of individual row element and print it
	
	public static void test6() {
		Scanner s=new Scanner(System.in);
		System.out.println("enter the size of row");
		int row=s.nextInt();
		System.out.println("enter the size of colume");
		int col=s.nextInt();
		
		int[][]a=new int[row][col];
		
		System.out.println("Enter the element");
		
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
		
				a[i][j]=s.nextInt();
			}
		}
		
		for(int i=0;i<a.length;i++) {
			int sum=0;
			for(int j=0;j<a[i].length;j++) {
			
				sum+=a[i][j];
				
			
				}
			System.out.println(sum);
		}
		
	}
	
	//wajp to perform product of all the digonal element in the array
	public static void test7() {
		Scanner s=new Scanner(System.in);
		System.out.println("enter the size of row");
		int row=s.nextInt();
		System.out.println("enter the size of colume");
		int col=s.nextInt();
		
		int[][]a=new int[row][col];
		
		System.out.println("Enter the element");
		
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
		
				a[i][j]=s.nextInt();
			}
		}
		
		for(int i=0;i<a.length;i++) {
			int product=1;
			for(int j=0;j<a[i].length;j++) {
			if(a[i]==a[j]) {
				product*=a[i][j];
				}
			}
			System.out.println(product);
		}
		
	}
}

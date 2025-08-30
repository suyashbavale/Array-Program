package ArrayProgram;

public class SearchElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		search();
	}

	/*
	 * Q.design a method to check the given element paresent in the array or not
	 * and print the index of the element or we also say liner search
	 */
	public static void search() {
		int input=50;
		
		int[]a= {10,20,30,40,50,60,70,80,90};
		
		for(int i=0;i<a.length;i++) {
			
			if(a[i]==input) {
			System.out.println("Element is paresent in the array at the index is "+i);
			break;
		       }
		}
	}
}

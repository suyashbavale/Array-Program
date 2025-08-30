package ArrayProgram;

public class CountElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		countElement();
	}
	/*
	 * Q.Design a method to count how many times the given element is existing in an
	 * array
	 */
	public static void countElement() {
		
        int input=50;
        int count=0;
		
		int[]a= {10,50,30,40,50,60,70,50,90};
		
		for(int i=0;i<a.length;i++) {
			
			if(a[i]==input) {
			   count++;
		       }
		}
		System.out.println(count);
	}
	
}

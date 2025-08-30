package ArrayProgram;

public class SumOfAllElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		sumOfAllElement();
	}

	/* Q.design a method to find sum of all the array element */
	 
	 public static void sumOfAllElement() {
		
			int[]a= {10,20,30,40,50,60,70,80,90};
			int sum=0;
			for(int i=0;i<a.length;i++) {
				sum+=a[i];
			}
			System.out.println(sum);
		 }
}

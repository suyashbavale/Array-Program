package ArrayProgram;

public class AvarageOfAllElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		avarageOfAllElement();
	}
	
	/* Q.design a method to find average of array element */
	 public static void avarageOfAllElement() {
			
			int[]a= {10,20,30,40,50,60,70,80,90};
			int sum=0;
			for(int i=0;i<a.length;i++) {
				sum+=a[i];
			}
			System.out.println(sum/a.length);
		 }

}

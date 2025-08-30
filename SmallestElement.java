package ArrayProgram;

public class SmallestElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		smallestElement();
	}

	/* Q.design a method to find first minimum in the array */
	public static void smallestElement() {
		
		int[]a= {10,6841,1,65,531,851,6531,31,64};
		int max=a[0];
		for(int i=0;i<a.length;i++) {
			if(max>a[i]) {
				max=a[i];
			}	
		}
		System.out.println(max);
   }
}

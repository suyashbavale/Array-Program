package ArrayProgram;

public class LargestElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		largestElement();
	}

	/* IMP Q.design a method to find largest element in the array */
	public static void largestElement() {
		
		
			
			int[]a= {10,6841,1,65,531,851,6531,31,64};
			int max=a[0];
			for(int i=0;i<a.length;i++) {
				if(max<a[i]) {
					max=a[i];
				}
			}
			System.out.println(max);
	}
}

package ArrayProgram;

public class MultiplactionOfElementExceptThatIndexElement {
	//
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] a= {1,2,3,4}; //output= {24,12,8,6} it is multiplaction except the index element 
		test1(a);		
	}
		public static void test1(int []a) {	
		        int[] b = new int[a.length];
		        for (int i = 0; i < a.length; i++) {
		            int product = 1;
		            for (int j = 0; j < a.length; j++) {
		                if (i != j) { 
		                    product = product * a[j];
		                }
		            }
		            b[i] = product;
		        }
		        for (int i = 0; i < b.length; i++) {
		            System.out.print(b[i] + " ");
		        }
		 }
}

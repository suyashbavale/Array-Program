package ArrayProgram;

public class ZigZag {
	//design a method to mearge two array in a zig zag array
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] a= {1,2,3,4};
		int []b= {5,6,7,8,9};
		test1(a,b);		
	}
	public static void test1(int []a,int []b) {
		
		 int[] c = new int[a.length+b.length];
		 int i=0;
		 int j=0;
		 int k=0;
		 
		 while(i<a.length ||j<b.length) {
			 if(i<a.length) {
				 c[k]=a[i];
				 k++;
				 i++;
			 }
			 if(j<b.length) {
				 c[k]=b[j];
				 k++;
				 j++;
			 }
		 }
		  for (int x = 0; x < c.length; x++) {
	            System.out.print(c[x]);
	        }
	}
}

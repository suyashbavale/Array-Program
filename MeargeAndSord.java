package ArrayProgram;

public class MeargeAndSord {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] a= {1,3,5};
		int []b= {2,4,6,8};
		test1(a,b);		
	}
	//design a method to mearge two array in sorted array
	public static void test1(int[] a, int[] b) {
		
	    int[] c = new int[a.length + b.length];
	    int i = 0, j = 0, k = 0;
	    // Merge while both arrays have elements
	    while (i < a.length && j < b.length) {
	        if (a[i] < b[j]) {
	            c[k] = a[i];
	            k++;
	            i++;
	        } else {
	            c[k] = b[j];
	            k++;
	            j++;
	        }
	    }
	    // Copy remaining elements from a[]
	    while (i < a.length) {
	        c[k] = a[i];
	        k++;
	        i++;
	    }
	    // Copy remaining elements from b[]
	    while (j < b.length) {
	        c[k] = b[j];
	        k++;
	        j++;
	    }
		  for (int x = 0; x < c.length; x++) {
	            System.out.print(c[x]);
	        }
	}
}

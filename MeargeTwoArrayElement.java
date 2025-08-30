package ArrayProgram;

public class MeargeTwoArrayElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] a= {1,2,3,4};
		int []b= {5,6,7,8,9};
		test1(a,b);
		test2(a,b);
	}
	//design a method to mearge element of both the  array
		public static void test1(int []a,int []b) {	
		        int[] c = new int[a.length+b.length];
		        int j=0;
		        for (int i = 0; i < c.length; i++) {
		                if (i <a.length) { 
		                   c[i]=a[i];
		                }else {
		                	c[i]=b[j];
		                	j++;
		                }
		        }
		        for (int i = 0; i < c.length; i++) {
		            System.out.print(c[i]);
		        }
		     }
		
		//second way to mearge the element
		public static void test2(int []a,int []b) {
			
			 int[] c = new int[a.length+b.length];
			 for(int i=0;i<a.length;i++) {
				 c[i]=a[i];
				 
			 }
			 int j=a.length;
			 for(int i=0;i<b.length;i++) {
				 c[j]=b[i];
				 j++;
			 }
			  for (int i = 0; i < c.length; i++) {
		            System.out.print(c[i]);
		        }
		}
}

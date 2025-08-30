package ArrayProgram;

public class UniqueElementInArray {


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] a= {1,2,3,4,1,5,2,6,3,7,4,8,5,9,6};
		test1(a);
	
			
	}
	//Q.Design a method to print the only the unique element from the array
		public static void test1(int []a) {	
			
			
			for(int i=0;i<a.length;i++) {
				
				int count=1;
				for(int j=i+1;j<a.length;j++) {
					
					if(a[i]==a[j]) {
				         count++;
				         a[j]=Integer.MIN_VALUE;
					}
				
				}
				if(a[i]!=Integer.MIN_VALUE && count<2) {
					System.out.println(a[i]);
			}
		}	
	}

}

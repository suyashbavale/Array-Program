package ArrayProgram;

public class MaximumValueAtEvenIndex {
	//Q.wajp to find to find the first maxixum value from the even index of array
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[]a= {10,6841,1,65,531,851,6531,31,64};
		int max=a[0];
		
		for(int i=0;i<a.length;i++) {
			if(i%2==0) {
			if(max<a[i]) {
				max=a[i];
				
			}
			
		}
		
    }
		System.out.println(max);	
	}

}

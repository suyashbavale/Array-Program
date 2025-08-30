package ArrayProgram;
//Q.design a method to remove the all the given element from the array
public class RemoveGivenElementFromArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int value=8;
		int count=0;
		int[]a= {1,2,8,3,4,8,5,6,8,7};
		
		for(int i=0;i<a.length;i++) {
			if(a[i]==8) {
				count++;
			}
		}
		
		int b[]=new int[a.length-count];
		int j=0;
		
		
		for(int i=0;i<a.length;i++) {
			
			if(a[i]!=value) {
				
				b[j]=a[i];
				j++;
			}
		}
		
		for(int i=0;i<b.length;i++) {
			System.out.println(b[i]);
		}
	}

}

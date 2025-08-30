package ArrayProgram;

public class RemoveElement {
	//Q.design a method to remove an array element and print the array
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int value=11;
		
		int arr[]= {8,11,2,3};
		int b[]=new int[arr.length-1];
		int j=0;
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]!=value) {
				
				b[j]=arr[i];
				j++;
			}
		}
		for(int i=0;i<b.length;i++) {
			System.out.println(b[i]);
		}
		
	}

}

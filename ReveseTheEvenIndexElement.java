package ArrayProgram;

public class ReveseTheEvenIndexElement {
//Q.wajp to reverse the even index element
	public static void main(String[] args) {
		
		
		 int arr[]= {0,1,2,3,4,5,6,8};
			int i=0;
			int j=arr.length-1;
			
			while(j%2!=0) {
				j--;
			}
			   while(i<j) {
	
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
				i+=2;
				j-=2;
				}
			
			
			
		display(arr);
			
		}
		public static void display(int arr[]) {
			for(int k=0;k<arr.length;k++) {
				System.out.print(arr[k]+" ");
			}
	}
}

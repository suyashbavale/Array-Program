package ArrayProgram;

public class ReverseFirstHalf {
//	Q.design a method to revese the first half element of the array
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int arr[]= {1,2,3,4,5,6,7,8};
			int i=0;
			int j=(arr.length-1)/2;
			 
			while(i<j) {
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
				i++;
				j--;
			}
			display(arr);
			
		}
		public static void display(int arr[]) {
			for(int k=0;k<arr.length;k++) {
				System.out.println(arr[k]+" ");
			}
		
	}

}

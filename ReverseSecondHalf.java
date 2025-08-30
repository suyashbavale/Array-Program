package ArrayProgram;

public class ReverseSecondHalf {
//	Q.design the method to revese second half element of array
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int arr[]= {1,2,3,4,5,6,7,8};
			int i=arr.length/2;
			int j=arr.length-1;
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

package ArrayProgram;

public class ReveseInGivenTwoIndex {
//	Q.design a method to revese array element between given range of index
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 int arr[]= {1,2,3,4,5,6,7,8};
			int i=2;
			int j=4;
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

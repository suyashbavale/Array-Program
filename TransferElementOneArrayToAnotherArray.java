package ArrayProgram;

public class TransferElementOneArrayToAnotherArray {
	//Q.design a method to copy one array element into another array element
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 int arr[]= {1,2,3,4,5,6,7,8};
		 int arr2[]= new int[arr.length];
		 for (int i=0;i<arr.length;i++) {
			 arr2=arr;
			 }
		 for (int j=0;j<arr2.length;j++) {
			 System.out.println(arr2[j]);
			 }
		 }
	}


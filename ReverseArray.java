package ArrayProgram;

public class ReverseArray {

	//design a method to revese the array element
	public static void main(String[] args) {
        int arr[]= {1,2,3,4,5,6,7,8};
		int i=0;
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
//	//second way to revese the array
//	public static void second() {
//		int arr[]= {1,2,3,4,5,6,7,8,9};
//		for(int i=arr.length-1;i>=0;i--) {
//			System.out.println(arr[i]);
//		}
//
//	}


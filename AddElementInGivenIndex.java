package ArrayProgram;

public class AddElementInGivenIndex {
	//Q.design a method to add and element in a given index of the array
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int index=1;//it is the index value to replace the value
	    int value=15;//it is the value to replace
				
	       int []arr= {8,6,11,3,14};
	       int []b=new int[arr.length+1];//
	       for (int i=0;i<index;i++) {
	    	   b[i]=arr[i];
	       }
			b[index]=value;
			for(int i=index;i<b.length-1;i++) {
				b[i+1]=arr[i];
			}
			display(b);
		}
			public static void display(int[]arr) {
				for (int i=0;i<arr.length;i++) {
					System.out.println(arr[i]);
				}
}

}

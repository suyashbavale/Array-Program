package ArrayProgram;

public class FrequencyOfArray {

	//Q.Design a method to print the occurance of each element or frequency in a array
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[]= {1,2,3,3,2,1,1,2,3,2};
		
		for(int i=0;i<arr.length;i++) {
			
			int count=1;
			for(int j=i+1;j<arr.length;j++) {
				
				if(arr[i]==arr[j]) {
					count++;
					/*
					 * if we reinitialize the value with the zero than it will not check the 0 in
					 * the array to overcame this we use the pre define method is MIN_VALUE()
					 * than it give the minimum value 
					 */		


				}
			}
			if(arr[i]!=Integer.MIN_VALUE) {
			System.err.println(arr[i] +" occerued in array "+count+" types");
		}
			}
	}

}

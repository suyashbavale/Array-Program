package ArrayProgram;

public class CountEvenNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		countEvenNumber();
	}

	/* Q.design a method to count number of even numbers in a array */
	
	public static void countEvenNumber() {
		
		int count=0;
		
        int[]a= {54,51,684,6845,64,65,684,68453,653,6};
		
		for(int i=0;i<a.length;i++) {
			
			if(a[i]%2==0) {
			   count++;
		       }
		}
		System.out.println(count);
	}
}

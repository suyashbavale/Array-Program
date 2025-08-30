package ArrayProgram;

public class SecondMaximum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int []a= {1,2,5,6,8,2,10,7,5,7,3};
		
		int max1=Integer.MIN_VALUE;
		int max2=Integer.MIN_VALUE;
		
		for(int i=0;i<a.length;i++) {
			if(max1<a[i]) {
				max2=max1;
				max1=a[i];
	}
			else if(max2<a[i]&& max1!=a[i]) {
				max2=a[i];
			}
		}
		System.out.println(max2);
	}

}

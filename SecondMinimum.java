package ArrayProgram;

public class SecondMinimum {
		public static void main(String[] args) {
			// TODO Auto-generated method stub

			int []a= {1,2,5,6,8,2,10,7,5,7,3};
			
			int min1=Integer.MAX_VALUE;
			int min2=Integer.MAX_VALUE;
			
			for(int i=0;i<a.length;i++) {
				if(min1>a[i]) {
					min2=min1;
					min1=a[i];
		}
				else if(min2>a[i]&& min1!=a[i]) {
					min2=a[i];
				}
			}
			System.out.println(min2);
		}

	}

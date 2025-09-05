package day5_array;

public class Array_Program1 {

	public static void main(String[] args) {

 //int a[]= {10, 20 ,30, 40 ,50	};
		
		int b[]= new int[5];
		b[0]=100;
		b[1]=200;
		b[2]=300;
		b[3]= 400;
		b[4]=500;
		
		/*System.out.println(b.length);
		
		for(int i=0; i<=b.length-1 ; i++)
		{
			System.out.println(b[i]);
		}*/
		
		//retriving the data using for each 
		
		for(int x:b)
		{
			System.out.println(x);
		}
		

		
		
		
	}
	
}

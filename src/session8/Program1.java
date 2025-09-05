package session8;

public class Program1 {
	public static void main(String[] args) {
		
		int  a[]={100,200,300,100,100,400,400};
		
		int num =100;
		
		 int count = 0;
		
		for(int i = 0; i <=a.length-1;i++) {
			
			if(a[i]==num)
			{
				count++;
			}
		}
		System.out.println("Total number of duplicate count is :"+count);
		
		
	}

}

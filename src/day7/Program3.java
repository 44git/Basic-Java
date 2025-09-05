package day7;

public class Program3 {
	
	public static void main(String[] args) {
		
		int a[]= { 10,20,30,40,50};
		
		int searchElement= 400;
		
		boolean status = false;
		
		for (int i =0;i<a.length;i++) {
			
			
			if(a[i]==searchElement) {
				System.out.println("Element found");
				status=true;
				break;
			}
			
			
		}
		
		if (status==false)
		{
			System.out.println("element bot found");
		}
		
		
		
	}

}

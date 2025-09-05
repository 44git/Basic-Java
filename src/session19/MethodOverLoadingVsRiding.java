package session19;


class ABC {
	

	
	void m1 (int a) 
	{
		System.out.println(a);
		
	}
	
   void m2(int b) {
	   System.out.println(b);
   }
}

class XYZ extends ABC{
	
	void m1(int a)// OverRiding
	{
		System.out.println(a*a);
	}
	void m2( int a, int b)//Over loading
	{
		
		System.out.println(a+b);
		
	}
}
public class MethodOverLoadingVsRiding {
	
	public static void main(String[] args) {
		XYZ obj1= new XYZ();
		obj1.m1(10);
		obj1.m2(20);
		obj1.m2(30,40);
		
		ABC obj2 = new ABC();
		obj2.m1(50);
		obj2.m2(60);
		
		
		
		
		
	}

}

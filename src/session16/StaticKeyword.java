package session16;

public class StaticKeyword {
	
	static int a=10;//Static variable
	int b= 20; // non static variable
	
	static void m1() {
		
		System.out.println("This is static method");
	}

	void m2() {
		
		System.out.println("This is non Static method");
		
	}
	
	void m() 
	{
		
		System.out.println(a);
		System.out.println(b);
		m1();
		m2();
		
		
	}
	
	public static void main(String[] args) {
		
	
		
		//static method can access non static stuff through object
		
		StaticKeyword obj1= new StaticKeyword();
		obj1.m2();
		obj1.m();
		System.out.println(obj1.b);
		//static method can access static stuff directly (without object)
		m1();
		System.out.println(a);
		
		
		
		
		
	}
}

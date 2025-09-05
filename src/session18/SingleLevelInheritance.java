package session18;

class A
{
	int a=100;
	void display()
	{
		System.out.println(a);
	}
}
	
class B extends A
{
	int b= 200;
	void show() {
		System.out.println(b);
	}
	
}


public class SingleLevelInheritance {
	
	public static void main(String[] args) {
		
		B bobj= new B();
		System.out.println(bobj.b);
		bobj.show();
	System.out.println(bobj.a);
	bobj.display();
		
	}
	
	

}

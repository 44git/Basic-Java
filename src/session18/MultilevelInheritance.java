package session18;



class AA
{
	int a=100;
	void display()
	{
		System.out.println(a);
	}
}
	
class BB extends AA
{
	int b= 200;
	void show() {
		System.out.println(b);
	}
}
	
	class CC extends BB
	{
		int c=300;
		void print() {
			
			System.out.println(c);
		}
	}
	


public class MultilevelInheritance {
	
public static void main(String[] args) {
		
		CC bobj= new CC();
		System.out.println(bobj.b);
		bobj.show();
	System.out.println(bobj.a);
	bobj.display();
	System.out.println(bobj.c);
	
	bobj.print();
	

		
	}

}


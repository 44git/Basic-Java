package session17;

class AA
{
	int a =100;
	void display() {
		System.out.println(a);
	}
}

class BB extends  AA
{
	
	int b =200;
	void show() {
		System.out.println(b);
	}
	
}

class CC extends BB{
	
	int c= 300;
	void print() {
		System.out.println(c);
	}
}


public class MultiLevelInheritance {
public static void main(String[] args) {
		
		CC cobj= new CC();
		System.out.println(cobj.a);
		System.out.println(cobj.b);
		System.out.println(cobj.c);
		
		cobj.display();
		cobj.show();
		cobj.print();
	}
	
	

}

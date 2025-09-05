package Session14;

public class Program1 {
	
	//Method OverLoading
	
	int a=10;
	int b=20;
	
	void Sum() {
		
		System.out.println(a+b);
	}
	
	void Sum(int x,int y) {
		
		System.out.println(x+y);
		
	}
	
	void Sum(int x, double y) {
		
		System.out.println(x+y);
	}
	
	void Sum(double y, int x) {
		
		System.out.println(x+y);
	}
	
	void Sum(int a, int b, int c) {
		
		System.out.println(a+b+c);
	}
	
	
	public static void main(String[] args) {
	
		Program1 obj1= new Program1();
		obj1.Sum();
		obj1.Sum(30,40);
		obj1.Sum(50.5, 10);
		obj1.Sum(20, 20.5);
		obj1.Sum(10,20,30);
		
		
	}

}

package session16;

public class ThisKeyWord {
	
	 int x,y;
	
	ThisKeyWord(int x ,int y)
	
	{
		this.x=x;
		this.y=y;
	}
	
	void display() {
		System.out.println(x);
		System.out.println(y);
	}
	
	public static void main(String[] args) {
		
		
		ThisKeyWord obj1= new ThisKeyWord(100,200);
		obj1.display();
	}
	
	
	
	
	
	

	

}

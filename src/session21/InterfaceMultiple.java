package session21;



public class InterfaceMultiple implements I1,I2 {
	
	public void m1() 
	{
		System.out.println(x);
	}
	
	 public void m2(){
		
		System.out.println(y);
	}
	
	public static void main(String[] args) {
		
		
		InterfaceMultiple obj1= new InterfaceMultiple();
		
		obj1.m1();
		obj1.m2();
		
	} 
	
	
	
	
	
	

}

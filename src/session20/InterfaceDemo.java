package session20;

public class InterfaceDemo implements Shape {
	
	 public void circle() {
		 
		 System.out.println("This is circle -abstract method");
		
	}
	 
	 void triangle() {
		 System.out.println("This is triangle");
	 }
	 
	 
	 
	 public static void main(String[] args) {
		 
		 //scenario 1
		
		 InterfaceDemo obj1= new InterfaceDemo();
		 obj1.circle();//abstract method
		 obj1.square();// default method
		 
		 Shape.rectangle();
		 
		 //Scenario 2:-We can create object reference for interface we cannot instantiate interface.
		 
		Shape sh= new InterfaceDemo();
		
		sh.circle();
		sh.square();
		 Shape.rectangle();
		 
		// sh.triangle // it will not work	coz method does not belonga to the interface
		 
	}

	

}

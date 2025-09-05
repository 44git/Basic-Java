package session20;

public interface Shape {
	
	 int lenght = 10;
	 int width=20;
	 
	    void circle() ;
	 
	 default void square(){
		 
		 System.out.println("This is square-default method");
		 
		 
	 }
	
	 static void rectangle() {
		 
		 System.out.println("This is rectangle static method");
		 
	 }
	

}

package Session12;

public class GreetingsMain {
	
	public static void main(String[] args) {
		
		
		Greetings obj1= new Greetings();
		obj1.m1();
		String s=obj1.m2();
		
		System.out.println(s);
		
	           //Or
		
		System.out.println(obj1.m2());
		
		obj1.m3("Charan");
		
		String s1=obj1.m4("Welcome");
		
		System.out.println(s1);
		
		
		
		
		
		
		
		
		
		
	}

}

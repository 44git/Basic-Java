package session23;

public class MultipleCatchBlock {
	
	public static void main(String[] args) {
		
		System.out.println("Program started......");
		
		String s=null;
		
		try {
			System.out.println(s.length());
		}
		/*catch(ArithmeticException e) {
			
			System.out.println("Handle  arithmetcic Exception");
			System.out.println(e.getMessage());
			
			
		}
		
		catch(NullPointerException f) {
			System.out.println("Handle null Exception");
			System.out.println(f.getMessage());// This will give the exception messages
			
		}*/
		
		//Or
		catch(Exception e) {
			
			System.out.println("Handle Exception");
			System.out.println(e.getMessage());// This will give the exception messages
			
		}
		
		
	}

}

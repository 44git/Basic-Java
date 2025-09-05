package session10;

public class StringVsStringBufferVsStringBuilder {
	
	public static void main(String[] args) {
		
		// String -Immutable
		
				String s= new String("Welcome");
				s.concat("to Java");
				System.out.println(s);// Immutable we can not change
				
	  //StringBuffer -Mutable
				
				StringBuffer bff= new StringBuffer("Welcome");
				bff.append(" to java");
				
				System.out.println(bff);
				
	//StringBuilder -Mutable
				
				StringBuilder bdr= new StringBuilder("Welcome");
				bdr.append(" to java");
				
				System.out.println(bdr);
				
	
				
				
				

	}

}

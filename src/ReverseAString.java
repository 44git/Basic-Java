
public class ReverseAString {
	
	public static void main(String[] args) {
		
//	     Approach 1
		String s="Welcome";
		String rev="";
		
		/*Object ch =s.charAt(1);
	
		//System.out.println(s.charAt(1));	
		
		for(int i =s.length()-1;i>=0;i--) {
			
			rev=rev+s.charAt(i);
			
			//System.out.println(s.charAt(i));
		}
	  System.out.println(rev);*/
	  
	// Approach 2 - 
	  
	  char a[]=s.toCharArray();
	  
	  for(int i =a.length-1;i>=0;i--) {
		  
		 // System.out.println(a[i]);
		  rev= rev+a[i];
	  }
	  
	  System.out.println(rev);
	}

}



              




          
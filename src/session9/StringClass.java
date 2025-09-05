package session9;

import java.util.Arrays;

public class StringClass {

	
	public static void main(String[] args) {
		
		String s = "Welcome";
		
		//or
		
		String s1 = new String(" to Java");
		
		String s2 =" Automation";
		
		//lenght()- to get teh lenght of the string (nuber of characters). it returns integer
		
		int len= s.length();
		
		"Welcome".length();
		
		
		System.out.println(s.length());
		
		System.out.println(len);
		
		//Concat()-to join the strings
		
		System.out.println(s+s1);
		System.out.println(s.concat(s1));
		
		System.out.println(s+s1+s2);
		
		System.out.println(s.concat(s1+s2));
		System.out.println((s+s1).concat(s2));
		
		System.out.println((s+s1).concat("Automation"));
		
		// trim()-- to remove right and left space of the string
		
		
		String s4 ="   Welcome   ";
		
		System.out.println(s4);
		s4.trim();
		System.out.println(s4.trim());
		
		
		//CharAt-- get the char based on the index
		
		s.charAt(2);
		
		
		System.out.println(s.charAt(3));
		
		//contain()- 
		
		System.out.println(s.contains("wel"));
		System.out.println(s.contains("cme"));
		
		
	
		// equals()---to compare the strings and it is case sensitive
		
		String s5 = "Welcome";
		
		System.out.println(s==s5);// normal way
		
		System.out.println(s.equals(s5));
		
		System.out.println(s.equals("Welcome"));
		
		//equalIgnoreCase(0- to compare the string and it is not case sensitive
		
		System.out.println(s.equalsIgnoreCase(s5));
		
		//replace()- replace single/multiple(sequence) character in a string
		
		String s6 =" Welcome to Java";
		
		System.out.println(s6.replace('W', 'x'));
		
		
		System.out.println(s6.replace("Welcome", "Anything"));
		
		//subsrting()-extract substring from main staring
		
		s="Welcome";
		
		s.substring(0, 3);
		System.out.println(s.substring(0, 3));
		
		//toLowerCase -toUppercase
		
System.out.println(s.toLowerCase());
System.out.println(s.toUpperCase());


//   split ()-- split the string into multiple parts based on delimeter

              String s7 = "abc@gmail.com";
              String a[] =s7.split("@");
              System.out.println(a[0]);
              System.out.println(a[1]);
              
              System.out.println(Arrays.toString(a));
              
              s7="xyz,abc@123";
              
           String arr1[]   =s7.split(",");
           
          System.out.println(arr1[0]);
          System.out.println(arr1[1]);
          
          String arr2[]=arr1[1].split("@");
          
          System.out.println(arr2[0]);
          System.out.println(arr2[1]);
          
          
         String s8= "John Kenedy";
         
         s8.toLowerCase().contains("john");
         
         System.out.println(s8.toLowerCase().contains("john"));
         
       String   s9="    A B  ";
       
       System.out.println(s9.trim());
       
       
       
          
          
          
          
              
              
              
              

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}

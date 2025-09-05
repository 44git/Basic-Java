package session10;

import java.util.Arrays;

public class MutableVsImmutable {
	
	public static void main(String[] args) {
		
		
		
		int a[]= {30,50,40,10,20};
		
		System.out.println(Arrays.toString(a));
		
		Arrays.sort(a);// Mutable 
		
		System.out.println(Arrays.toString(a));
		
		//Immutable
	
		
		String s1= new String ("Welcome");
		
		String s2=s1.concat("to java");
		
		System.out.println(s2);//We cant change the value
	}

}

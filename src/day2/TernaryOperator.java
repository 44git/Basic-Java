package day2;

public class TernaryOperator {
	//var = exp? rsult 1 : result 2;
	public static void main(String[] args) {
		
		int a = 10;
		int b = 20;
		
		int x= (a>b)? a:b;
		
		System.out.println(x);
		
		//ex 2
		int  y = (1==1)? a:b;
		
		System.out.println(y);
		
	//Ex 3
		
		int person_age = 30;
		
		String res= (person_age>18)?"eligible" : "not eligible";
		System.out.println(res);
		
		
		
		
	}

}

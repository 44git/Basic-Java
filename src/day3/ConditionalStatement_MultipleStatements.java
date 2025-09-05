package day3;

public class ConditionalStatement_MultipleStatements {
	
	public static void main(String[] args) {
		
		if(true)
		{
			if(false) {
				System.out.println("abc");
			}
			else {
				System.out.println("Xyz");
			}
		}else {
			System.out.println("123");
		}
	}

}

package session22;

public class WrapperExamle {

	//Converting string type in to int primitive type
	//String s="Welcome";// can not convert in to int 
	
	
			
			public static void main(String[] args) {
				
				
				
				String s1= "10";
				String s2="20";
				//Integer.parseInt(String value)
				
				System.out.println(s1+s2);
				
				int val1=Integer.parseInt(s1);
				int val2=Integer.parseInt(s2);
				
				System.out.println(val1+val2);
				
				String s3 = "10.5";
				String s4="20.0";
				
				System.out.println(Double.parseDouble(s3)+Double.parseDouble(s4));
				
				String s5="true";
				String s6="Welcome";
				System.out.println(Boolean.parseBoolean(s5));
				System.out.println(Boolean.parseBoolean(s6));

				
				
				int a=10;
				double d = 10.5;
				char c='A';
				boolean b= true;
				
				System.out.println(String.valueOf(a));
				
				String str=String.valueOf(d);
				System.out.println(str);
				
				 str=String.valueOf(c);
				 System.out.println(c);
				 str=String.valueOf(b);
				 
			System.out.println(b);
				 
				


				
				
				
			
			}
}

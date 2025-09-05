package day11;

public class ClassAndObject_Concept {
	
	//Variable
	int eid;
	String ename;
	String job;
	int sal;
	
	//Method
	
	 void display(){
		 
		System.out.println(eid);
		System.out.println(ename);
		System.out.println(job);
		System.out.println(sal);
	
	}
	 
	 //Main Method
	 public static void main(String[] args) {
		
		 
	
		 //creating object
		
		 ClassAndObject_Concept obj1=new  ClassAndObject_Concept();
		 
		 obj1.eid=101;
		 obj1.ename="Chnadana";
		 obj1.job="Manager";
		 obj1.sal=50000;
		 obj1.display();
		 
		 
		 ClassAndObject_Concept obj2=new  ClassAndObject_Concept();
		 obj2.eid=102;
		 obj2.ename="Charan";
		 obj2.job="Engineer";
		 obj2.sal=60000;
		 obj2.display();
		 
		 
	}
	 
	 
	 
	 

}

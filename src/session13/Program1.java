package session13;

public class Program1 {
	
	int sid;
	String sname;
	char sgrade;
	
	void printStudentData() {
		
		System.out.println(sid);
		System.out.println(sname);
		System.out.println(sgrade);
		
		
	}
	
	Program1(int id,String name,char grade)
	{
		sid=id;
		sname=name;
		sgrade=grade;
		
		
	}
	
	public static void main(String[] args)
	{
		Program1 obj= new Program1(102,"Chandana",'A');
		obj.printStudentData();
		
	}

}

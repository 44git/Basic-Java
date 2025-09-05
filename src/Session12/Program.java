package Session12;

public class Program {
	
	//program to initilize the variable through method
	
	int sid;
	String sname;
	char sgrade;
	
	void printStudentData() {
		
		System.out.println(sid+" "+sname+" "+sgrade);
	}
	
	void initilizeStudentData(int id, String name,char grade)
	
	{
		sid=id;
		sname=name;
		sgrade=grade;
		
		
	}
	
	public static void main(String[] args) {
		
		Program obj= new Program();
		obj.initilizeStudentData(101, "David", 'A');
		obj.printStudentData();
		
	}
	
	
}

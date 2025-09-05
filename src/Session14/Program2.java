package Session14;

public class Program2 {
	
	//Constructor OverLoading
	
	double width,height,depth;
	
	Program2()
	{
		
		width=0;
		height=0;
		depth= 0;
		
		
		//width=height=depth=0;
		
	}

	
	Program2(double w, double h, double d)
	
	{
		width=w;
		height=h;
		depth= d;
	}
	
	
	Program2(double len){
		
		
	}
	
	 double Volume(){
		
		return( width*height*depth);
		
	}
	 public static void main(String[] args) {
		 
		 Program2 obj1= new Program2(10.5,20.5,30.5);
		 
		 obj1.Volume();
		 
		 System.out.println(obj1.Volume());
		
	}
}

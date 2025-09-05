package day6;

public class Array_program2 {
	
	//declearing 2 dimentional array
	
	
	public static void main(String[] args) {
		//First approch to declear two dimensional array
		int a[][]= new int[3][2];
		a[0][0]=100;
		a[0][1]=200;
		a[1][0]=300;
		a[1][1]=400;
		a[2][0]=500;
		a[2][1]=600;
	    
	    //second approach to declear the two dimensioal array
	    	
	    int b[][]= { {10,20,30},
	    		   {40,50,60},
	               {70,80,90}, 
	    		   {100,110,120}};
	    
	    System.out.println(a.length);
	    System.out.println(a[0].length);
	    
	    }
	
	

	}
	
	



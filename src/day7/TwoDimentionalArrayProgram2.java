package day7;

public class TwoDimentionalArrayProgram2 {
	//find  multiple value from an array using for each loop
	public static void main(String[] args) {
		
		int a[][]= { {100,200},{300,400},{500,600}};
		
		for (int x[]:a)
		{
			for(int y :x) {
				System.out.print(" "+ y);
			}
			System.out.println();
		}
		
	}

}

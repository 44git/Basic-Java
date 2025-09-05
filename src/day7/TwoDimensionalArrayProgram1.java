package day7;

public class TwoDimensionalArrayProgram1 {
	//Find multiple value from an array using for loop
public static void main(String[] args) {
	
	int a[][]= { {100,200},{300,400},{500,600}};
	
	
	for(int r = 0;r<a.length;r++) {
		
		for(int c=0;c<=a[0].length-1;c++) {
			
			System.out.print(" "+a[r][c]);
		}
		System.out.println();
		
		
	}
}

}

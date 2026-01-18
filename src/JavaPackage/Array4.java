package JavaPackage;

public class Array4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[][] = {{1, 2, 3,7}, {4, 5, 7,7}, {7, 9, 5}};
		// Total no of rows 
		
		int row = a.length;
		System.out.println(row); //3
		
		// total no of Columns 
		
		int col = a[0].length;
		System.out.println(col); // 4
		
		// Print all vaues in matrix form 
		// Outer loop
		
		for(int i = 0; i < row; i++) {
			
			// inner loop
			
			for(int j =0; j < col; j++) {
				System.out.print(a[i][j] +  "  ");
				
			}
			System.out.println();
	}
	}
}

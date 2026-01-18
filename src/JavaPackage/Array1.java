package JavaPackage;

public class Array1 {
	public static void main(String[] args) {
		// declaring an array
		
		int a[] = new int[5];
		//Print the length of an array
		System.out.println(a.length);
		
		//Print the default value of an interger values
		
		for(int i = 0; i < a.length; i++)
			
			System.out.println(a[i]);
	
	
	//assigning values to array
	
	a[0] = 8;
	a[4] = 9;
	a[3] = 44;
	a[1] = 87;
	a[2] = 99;
	
	//Print the array elemenrs
	
	for(int i = 0; i < a.length; i++) {
		
		System.out.println(a[i]);

}
}}

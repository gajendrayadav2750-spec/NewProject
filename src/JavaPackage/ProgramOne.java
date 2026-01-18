package JavaPackage;

public class ProgramOne {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Declaring an array
		int a[] = new int[5];
		
		//Print the length of an array 
		System.out.println(a.length);
		
		// prinr the default values 
		
		for(int i = 0; i < a.length; i++) {
			System.out.println(a[i]);
		}
		
		// Declare the array values
		
		a[0] = 30;
		a[1] = 76;
		a[2] = 4;
		a[3] = 8;
		a[4] = 23;
				
		//a[5] = 10;
		System.out.println(a[3]);
		System.out.println(a[4]);
		System.out.println(a[0]);
		System.out.println(a[2]);
		System.out.println(a[1]);
		
	}
}

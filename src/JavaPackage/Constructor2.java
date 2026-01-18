package JavaPackage;

public class Constructor2 {
	
	int id;  // Global Variable
	String name;  // Global Variable
	String address;  // Global Variable
	
	
	// Default constructor
	
	Constructor2(){
		
		System.out.println("Hello default constructor");
	}
	
	// Parameterized constructor
	Constructor2(int a, string b, String c){  
		id = a;
		name = b;
		address = c;
		
		System.out.println();
	}
	
	// Non Static method
	
	public void displaying() {
		System.out.println( id + "  "+ name + "  " address  );
	}
}


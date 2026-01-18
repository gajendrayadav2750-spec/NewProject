package JavaPackage;

public class Encapsulation1 {
	String name; // Global variable 
	int b;       //Global variable
	final int c = 2;   // final variable
	
	public void a() {
		// c = 5;  final variable can't change the value
	}
	
	// final method 
	
	final void d() {
		System.out.println("final method");	
	}
	
	public void setName(String s) {
		name = s;
		b = 5;
		System.out.println(b);
		System.out.println(c);
	}
	public Object getName() {
		return name;
	}
}



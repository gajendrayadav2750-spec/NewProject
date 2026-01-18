 package JavaPackage;

public class MethodOverriding6 extends MethodOverriding5 {
	
	public void cook() {
		System.out.println("mom is cooking");
	}
	
	public void angry() {
		System.out.println("father is angry ");
	}
	
	public static void main(String[] args) {
		MethodOverriding5 mo5 = new MethodOverriding6();
		
		mo5.cook();
		mo5.eat();
		mo5.handwash();
		
		
		MethodOverriding6 mo6 = new MethodOverriding6();
		
		mo6.angry();
		
	}
	}


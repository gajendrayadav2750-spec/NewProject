package JavaPackage;

public class Interface5 extends Inheritance1 implements Interface3,Interface4  {

	@Override
	
	public void a() {
		// TODO Auto-generated method stub
		System.out.println("a method");
	
			// TODO Auto-generated method stub 
	}	
	public void b() {
		System.out.println("b method");
		// TODO Auto-generated method stub		
	} 
	
	public static void main(String[] args) {
		
		Interface5 i5 = new Interface5();
		i5.a();
		i5.b();
		
	}
}

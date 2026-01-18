package JavaPackage;

public class ExceptionHandling1 {
	
	public static void main(String[] args) {
		

	
	String s = null;

	try {
		System.out.println(s.length());
	} catch (Exception e) {
	   //e.printStackTrace();
	}
	System.out.println("exception handling");
	}
}
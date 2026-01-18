package JavaPackage;

public class ExceptionHandling {
	
	public static void main(String[] args) {
		
		
		try {
		int a = 5/0;
		}catch(ArithmeticException a) {
			//a.printStackTrace();
		 
		}
		
		System.out.println("Hello Exception is handled");
	}
	}

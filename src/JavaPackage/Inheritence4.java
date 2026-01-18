package JavaPackage;

public class Inheritence4 extends Inheritance3 {
	
	public void multiply(int x , int y) {
		
		z = x * y;
		System.out.println(z);
		}
	
	public static void main(String[] args) {
		
		Inheritence4 i4 = new Inheritence4();
		
		int x = 30,  y = 70;
		
		i4.add(x, x);
		i4.substract(x, y);
		i4.multiply(x, y);
		
	}

	}



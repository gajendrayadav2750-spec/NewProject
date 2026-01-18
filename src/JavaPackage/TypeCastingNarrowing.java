package JavaPackage;

public class TypeCastingNarrowing {
	
	public static void main(String[] args) {
		
		// Double to int conversion
		
		double b = 5.9;
		int a = (int) b;
		
		System.out.println(b);
		System.out.println(a);
	
	// String to int conversion
	
	String s = "10";
	int i = Integer.parseInt(s);
	System.out.println(i);
	
	// Int to string Conversion
	
	int z = 5;
	String t = String.valueOf(z);
	System.out.println(t.length());
	
}
}
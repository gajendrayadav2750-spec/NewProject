package JavaPackage;

public class NewProgramReversed {

	public static void main(String[] args) {
		String a = "GAJENDRA";
		String reversed = "";
		
		for(int i = a.length()-1; i >= 0; i--) {
			reversed += a.charAt(i);
		}
		System.out.println("Reversesd the string: " + reversed);
	}
}
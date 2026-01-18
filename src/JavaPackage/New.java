package JavaPackage;

public class New {

	public static void main(String[] args) {

		String name = "Brijesh";
		String reversed = "";

		// Loop to reverse the string
		for (int i = name.length() - 1; i >= 0; i--) {
			reversed += name.charAt(i);
		}

		// Print the reversed string once
		System.out.println("reversed string: " + reversed);
	}
}

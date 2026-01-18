package JavaPackage;

public class ProgramTwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// declaring an string 
		
		String name = "G A J E N D D A";
		String reversed = "";
		
		for(int i = name.length()-1; i>=0; i--) {
			reversed += name.charAt(i);
		}
		System.out.println("reverses :" + reversed );

	}

}

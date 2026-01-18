package JavaPackage;

public class Array2 {

	public static void main(String[] args) {
		
		//we can write an array in this fashion as well 
		
		int b[] = {1, 2, 3, 4, 5}; // defining an int type array
		
		String s[] = {"Hello","Gajendra"}; // Defing sring type array		
		
		Object a[] = {1,2,3,4,'s',3>5,3.6,"yadav"};  // definiing object type array
		
		System.out.println(a.length); // 8
		System.out.println(b.length); // 5
		System.out.println(s.length); // 2
		
		System.out.println(a[5]); // False
		System.out.println(s[1]); // Gajendra
		System.out.println(b[2]);
		
		//now modifying an array value using index
		
		a[4] = "sumit";
		System.out.println(a[4]);
	}
}

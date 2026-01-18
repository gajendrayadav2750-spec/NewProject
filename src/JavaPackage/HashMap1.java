package JavaPackage;

import java.util.HashMap;

public class HashMap1 {
	
	public static void main(String[] args) {
		
		HashMap<Integer, String> hm = new HashMap<Integer, String>();
		
		
		hm.put(1, "Jan");
		hm.put(2, "Feb");
		hm.put(4, "Mar");
		hm.put(3, "Mar");
		hm.put(0, "0");
		
		System.out.println(hm.get(1));
		System.out.println(hm.get(2));
	    System.out.println(hm.get(3));
	    System.err.println(hm.get(0));
	}
}
package JavaPackage;

import java.util.ArrayList;

public class ArrayList1 {

	public static void main(String[] args) {
		//creating array list 
		
	    ArrayList<Object> obj = new ArrayList<Object>();
	    
	    // Adding objects in array list it will work as a runtime
	    
	    obj.add(1);
	    obj.add(1,"Selenium");
	    obj.add(3<9);
	    obj.add(3.7);
	    obj.add(1);
	    obj.add('a');
	    obj.add("tt");
	    
	    
	    //Print array element first way
	    System.out.println(obj);
	    
	    // Print array element using for each loop
	    
	    for(Object b : obj) {
	    System.out.println(b);
	    
	    
	}
	}
}

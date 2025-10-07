package pak;

import java.util.ArrayList;
import java.util.LinkedList;

public class Linklist {

	public static void main(String[] args) {

		ArrayList<String> m = new ArrayList<String>();
		m.add("Biryani");
		m.add("korma");
		m.add("labby sheeri");
		System.out.println("ArrayList is"+m);
		System.out.println(m.size());
		m.remove("korma");
		System.out.println("index of biryani is:  " +m.indexOf("Biryani"));
		m.add("Falooda");
		String[] arr = new String[m.size()];
		System.out.print("[");
		for(String i:arr){
			System.out.println(i);
                System.out.print(", ");
            }System.out.print("]");
            
            m.clear();
            System.out.println(m);
		}
		
		
	}



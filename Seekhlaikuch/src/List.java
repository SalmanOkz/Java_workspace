import java.util.*;
public class List {

	public static void main(String[] args) {
		LinkedList<String> str = new LinkedList<String>();
		str.addFirst("Afridi");
		str.addFirst("Shahid");
		str.addFirst("hu");
		str.addFirst("mai");
		
		System.out.println(str);
		
		str.remove(3);
		System.out.println(str);
		
		str.addLast("khan");
		System.out.println(str);
		System.out.println(str.size());
		
		str.addLast("Afridi");
		
		for (int i =0 ; i<str.size();i++){
			System.out.print(str.get(i) + " -> ");
			
		}
	System.out.println("null");

	}

}

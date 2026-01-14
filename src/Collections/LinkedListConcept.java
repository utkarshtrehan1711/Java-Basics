
package Collections;

import java.util.LinkedList;

public class LinkedListConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LinkedList <String> ll =new LinkedList<String>();
		ll.add("one");
		ll.add("two");
		ll.add("three");
		ll.add("four");
		ll.add("five");
		
		//print
		System.out.println(ll);
		
		ll.addFirst("First");
		ll.addLast("Last");
		System.out.println(ll);
		
		//get
		System.out.println(ll.get(0));
		
		//set
		ll.set(0,"Tom");
		System.out.println(ll.get(0));
		System.out.println("Now "+ll);
		
		//remove
		ll.remove(0);
		System.out.println("Now "+ll);
		
		for (int i=0;i<ll.size();i++) {
			System.out.print(ll.get(i)+ " ");
		}
	}

}

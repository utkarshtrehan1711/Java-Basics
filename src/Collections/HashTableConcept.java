package Collections;

import java.util.HashSet;
import java.util.Hashtable;

public class HashTableConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Hashtable h=new Hashtable();
		h.put("A", "test");
		h.put("B", "test1");
		h.put("C", "test2");
		h.put("D", "test3");
		h.put("1", "one");
		System.out.println(h.size());
		
		System.out.println(h.get("C"));
		
		Hashtable <Integer,String>h1=new Hashtable<Integer,String>();
		h1.put(1, "test");
		h1.put(2, "test1");
		h1.put(3, "test2");
		h1.put(4, "test3");
		h1.put(1, "one");
		//h1.put(null, "Berlin"); // Not in HashTable
		System.out.println(h1.size());
		
		for (Integer i :h1.keySet())
		{
			System.out.println(" Key "+ i + " Value "+ h1.get(i));
		}

	}

}

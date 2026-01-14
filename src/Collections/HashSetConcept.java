package Collections;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class HashSetConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashSet <Integer>hs=new HashSet<Integer>();
		hs.add(23);
		hs.add(23);
		hs.add(45);
		hs.add(98);
		
		System.out.println(hs);
		
		
		HashSet <Integer>hss=new HashSet<Integer>();hss.add(23);
		hss.add(63);
		hss.add(98);
		hss.add(64);
		
		System.out.println(hss);
		hs.addAll(hss);
		System.out.println(hs);
		
		LinkedHashSet <Integer>hl=new LinkedHashSet<Integer>();
		hl.add(63);
		hl.add(98);
		hl.add(64);
		hl.add(83);
		hl.add(18);
		hl.add(60);
		
		System.out.println(hl);
	}

}

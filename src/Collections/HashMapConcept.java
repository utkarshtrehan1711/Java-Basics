package Collections;

import java.util.ArrayList;
import java.util.HashMap;

public class HashMapConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashMap <String,String> hm=new HashMap<String,String>();
		hm.put("India", "New Delhi");
		hm.put("USA", "Washington DC");
		hm.put("UK", "London");
		hm.put("France", "Paris");
		
		for(String s:hm.keySet()) {
			System.out.println(s + " Capital is "+ hm.get(s));
		}
		
		hm.put(null, "Berlin");
		hm.put(null, "Russia");
		
		System.out.println("***********************");
		
		for (String i : hm.values())
{
			System.out.println(" Values is "+ i);
}
	
		for(String s:hm.keySet()) {
			System.out.println(s + " Capital is "+ hm.get(s));
		}
		
		ArrayList <String> ar=new ArrayList<String>(hm.keySet());
		System.out.println(" Key is "+ ar);
		
		ArrayList <String> arr=new ArrayList<String>(hm.values());
		System.out.println(" Values is "+ arr);
		

	}

}

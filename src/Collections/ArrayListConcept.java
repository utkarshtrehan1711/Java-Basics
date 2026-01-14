package Collections;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListConcept {

	public static <E> void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList ar=new ArrayList(); // non-generic
		ar.add(20);
		ar.add(30);
		
		System.out.println ("Size " + ar.size());
		
		ar.add(40);
		ar.add(50);
		System.out.println ("Size " + ar.size());
		
		
		ar.add("Utkarsh");
		ar.add(12.89);
		System.out.println (" " + ar.get(4));
		System.out.println ("Size " + ar.size());
		
for (int i=0;i<ar.size();i++) {
	System.out.println ("Elements at Index "+ i +"=" + ar.get(i));
	
}

ArrayList <Integer> arr =new ArrayList<Integer>();

arr.add(12);
arr.add(50);

System.out.println ("Size  " + arr.size());

ArrayList <Integer> arrr =new ArrayList<Integer>();
//arr.addAll(ar);
//System.out.println ("Add "+ arr);

//arr.removeAll(ar);
//System.out.println ("Add "+ arr);

arr.retainAll(ar);
System.out.println ("Add "+ arr);


//Iterator as we dont know data type

//ArrayList <E> ar1 =new ArrayList<E>();

//Employee Object

Employee e1=new Employee ("Utkarsh" ,27,"QA");
Employee e2=new Employee ("Alia" ,26,"BA");
Employee e3=new Employee ("Trehan" ,29,"Dev");

// Create Arraylist

ArrayList <Employee> ar2 =new ArrayList<Employee>();
ar2.add(e3);
ar2.add(e2);
ar2.add(e1);

Iterator <Employee> it=ar2.iterator();

while(it.hasNext()) {
	
	Employee emp=it.next();
	System.out.println (emp.age);
	System.out.println (emp.name);
	System.out.println (emp.dept);
	
}
		
	}

}

package Coding;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Scanner;

public class CodingNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner obj= new Scanner(System.in);
		System.out.println("How many numbers");
int n=obj.nextInt();
ArrayList<Integer> arr=new ArrayList<Integer>();
		for(int i=0;i<n;i++) {
			
			int a[]=new int[n];
			
					a[i]=obj.nextInt();
			arr.add(a[i]);
		}
		
		
		System.out.println("Numbers are "+arr);
		System.out.println("Sorting ");
		Collections.sort(arr);
		System.out.println("Sequence "+arr);
		
		System.out.println("Greatest "+ Collections.max(arr));
		System.out.println("Smallest "+ Collections.min(arr));
		Collections.reverse(arr);
		System.out.println("Reversing " + arr);
		HashSet<Integer> set=new HashSet<Integer>();
		for (int i=0;i<arr.size();i++) {
			if(!set.add(arr.get(i))) {
				System.out.println("Duplicate Found "+arr.get(i));
			}
		}
		
		HashSet<Integer> uni=new HashSet<Integer>(arr);
		for(Integer i:uni) {
			System.out.println("Frequency of "+ i +" is " +Collections.frequency(arr, i));
		}
		
		System.out.println("Removed Duplicates " + uni);
		
	}
	

}

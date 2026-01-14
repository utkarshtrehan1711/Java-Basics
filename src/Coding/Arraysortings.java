package Coding;

import java.util.Scanner;

public class Arraysortings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner obj=new Scanner(System.in);
		
		System.out.println("How many Number");
		int n=obj.nextInt();
		int ar[]=new int[n];
		for(int i=0; i<n;i++) {
			ar[i]=obj.nextInt();
		}
		
		int temp;
for(int i=0;i<ar.length;i++) {
			
			for(int j=i+1;j<ar.length;j++) {
				
				if(ar[i]==ar[j]){
					
					System.out.println("Duplicate Found "+ar[i]);
				
				}
			}
		}
		
		for(int i=0;i<ar.length;i++) {
			
			for(int j=i+1;j<ar.length;j++) {
				
				if(ar[i]>ar[j]){
					
				
				temp=ar[i];
				ar[i]=ar[j];
				ar[j]=temp;
				}
			}
		}
		for(int i=0;i<ar.length;i++) {
			System.out.println(+ar[i]+" ");
			
		}
		System.out.println("Smallest Number "+ar[0]);
		System.out.println("Largest Number "+ar[ar.length-1]);
		
for(int i=0;i<ar.length;i++) {
			
			for(int j=i+1;j<ar.length;j++) {
				
				if(ar[i]<ar[j]){
					
				
				temp=ar[i];
				ar[i]=ar[j];
				ar[j]=temp;
				}
			}
		}
		for(int i=0;i<ar.length;i++) {
			System.out.println(+ar[i]+" ");
			
		}
		System.out.println("Largest Number "+ar[0]);
		System.out.println("Second Largest Number "+ar[1]);
		System.out.println("smallest Number "+ar[ar.length-1]);
		
		
		
		

	}

}

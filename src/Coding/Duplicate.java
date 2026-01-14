package Coding;

import java.util.Scanner;

public class Duplicate {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
Scanner obj=new Scanner(System.in);
		
		System.out.println("How many Number");
		int n=obj.nextInt();
		int ar[]=new int[n];
		for(int i=0; i<n;i++) {
			ar[i]=obj.nextInt();
		}
		int d=0;
		

int temp;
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
	
	 System.out.print(+ar[i]+ " ");
}

for(int i=0;i<ar.length;i++) {
	
	for(int j=i+1;j<ar.length;j++) {
		
		if(ar[i]==ar[j]){
			
			System.out.println("Duplicate Found "+ar[i]);
			d++;
		
		}
	}
	
}
  if(d>=1) {
	 System.out.print(ar[0]+ " ");
	  for(int i=1;i<ar.length;i++) {
		  
		  if(ar[i]!=ar[i-1]) {
			  System.out.print(ar[i]+ " ");  
		  }
		  
	  }
  }

	}

}

package Coding;

import java.util.Scanner;

public class EvenOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner obj=new Scanner(System.in);
		int n=obj.nextInt();
		int even=0;
		int odd=0;
		for(int i=1;i<=n;i++) {
			if(i%2==0) {
				even=even+i;
			}
			else
			{
				odd=odd+i;
			}
			
		}
		System.out.println("Even " +even);
		System.out.println("Odd " +odd);
		
	}

}

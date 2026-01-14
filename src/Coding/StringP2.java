package Coding;

import java.util.Scanner;

public class StringP2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner obj=new Scanner(System.in);
		String line=obj.nextLine();
		String word= "";
		
		String []s=line.split(" ");
		
		for (int i=s.length-1; i>=0;i--) {
			
			word=word+s[i]+ " ";
		}
				
System.out.println(word);
	}

}

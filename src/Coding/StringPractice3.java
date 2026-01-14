package Coding;

import java.util.Scanner;

public class StringPractice3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner obj=new Scanner(System.in);
		System.out.println("Enter a string:");
		String line=obj.nextLine();
		String word;
		
		String ans="";
		String []s=line.split(" ");
		
		for (int i=0;i<=s.length-1;i++) {
			
			word=s[i];
			String rev="";
			
			for (int j=word.length()-1;j>=0;j--) {
				
				
				rev=rev+word.charAt(j);
				
			}
			
			ans=ans+rev+" ";
		}
		System.out.println(ans);
		
		//upper and lower case
		
		String upper="";
		upper=upper+Character.toUpperCase(line.charAt(0))+ line.substring(1);
		System.out.println("Case String: "+upper);
		
		String upp="";
		upp=upp+Character.toUpperCase(line.charAt(0))+line.substring(1,line.length()-1)+Character.toUpperCase(line.charAt(line.length()-1));
		System.out.println(upp);
		String up="";
		for (int i=0;i<=s.length-1;i++) {
			
			String words=s[i];
			up=up+Character.toUpperCase(words.charAt(0)) +words.substring(1)+" ";
		}
		System.out.println(up);
	}

}

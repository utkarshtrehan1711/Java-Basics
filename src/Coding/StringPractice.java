package Coding;

import java.util.Scanner;

public class StringPractice {

	public static void main(String[] args) {
		
		Scanner obj=new Scanner(System.in);
		System.out.println("Enter a string:");
		String line=obj.nextLine();
		String rev= "";
		
		
		for (int i=line.length()-1;i>=0;i--) {
			
			rev=rev+line.charAt(i);
			
			
			
			
		}
		System.out.println("Reversed string is:"+rev);
		
		String linee="Are hatt #@!$%^&*(";
		int v=0;
		
		
		
		for(int i=0;i<linee.length();i++) {
			char ch=linee.charAt(i);
			
			if(!Character.isLetterOrDigit(ch) && ch !=' ') {
				v++;
				System.out.println("Special Character: "+ch);
			}
			
			/*if(ch=='!' || ch=='@' || ch=='#' || ch=='$'|| ch=='%' || ch=='^'|| ch=='&'|| ch=='*'|| ch=='('|| ch==')' || ch=='-'|| ch=='+' ||ch=='_' ||ch=='+' ||ch=='`' || ch=='~') {
				v++;
			}*/
		}
		if(v>=1) {
			System.out.println("Special Character found: ");
			linee=linee.replaceAll("[^a-zA-Z0-9]", " ");
		System.out.println("Special Character removed: "+linee);
		}
		
		else {
			System.out.println("Special Character Not found: "+linee);
		}
	}

}

package Coding;

public class Stringlines {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String line="My Name is Utkarsh and age is 29";
		
	line=line.toLowerCase();
	int v=0;
	int c=0;
	int d=0;
	int s=0;
	
	for(int i=0;i<=line.length()-1;i++) {
		
		char ch=line.charAt(i);
		
		if(ch=='a' || ch=='e'|| ch=='i'|| ch=='o'|| ch=='u') {
			v++;
		}
		if(ch>='0' && ch<='9') {
			d++;
			
		}
		if(ch>='a' && ch<='z') {
			c++;
		}
		if (ch==' ') {
			s++;
		}
	}
	System.out.println("Vowels "+v);
	System.out.println("consotant "+c);
	System.out.println("digits "+d);
	System.out.println("Space "+s);
	}

}

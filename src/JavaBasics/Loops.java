package JavaBasics;

public class Loops {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i=1;
		System.out.println("*******While loop*******");
		while(i<5) {
			System.out.println(i);
			i++;
		}
		System.out.println("******Do While*******");
		do {
			System.out.println(i);
			i++;
		}
		while(i>8);
		System.out.println("*****For Loop*******");
		for(int j=0;j<=5;j++) {
			
			System.out.println(j);
		}
		System.out.println("*******Reverese For loop*******");
		
for(int l=10;l>=5;l--) {
			
			System.out.println(l);
		}
		System.out.println("*******Break*******");
for(int k=0;k<=5;k++) {
			
			
			if(k==3) {
				break;
				
			}
			System.out.println(k);
		}
System.out.println("*******Continue*******");
for(int m=0;m<=5;m++) {
	
	
	if(m==3) {
		continue;
		
	}
	System.out.println(m);
}


	}

}

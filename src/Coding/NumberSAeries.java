package Coding;

public class NumberSAeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num=23;
		int n=num;
		int rev=0;
		
		while(n>=1) {
			
			int d=n%10;
			rev=(rev*10)+d;
			n=n/10;
			
		}
		System.out.println(rev);
		
		// Prime
		int c=0;
		for(int i=1;i<=num;i++) {
			
			if(num%i==0)
				c++;
		}
		if(c==2) {
		System.out.println("Prime");
		}
		
		else
		{
			System.out.println(" oDD");
		}
		//Fibonaci
		int f=0,s=1;
		System.out.print(f+" "+s+" ");
		for(int i=1;i<num;i++) {
			int t=f+s;
			System.out.print(t+" ");
			f=s;
			s=t;
			
			
		}

	}

}

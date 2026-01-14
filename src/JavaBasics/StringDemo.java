package JavaBasics;

public class StringDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i=10;
		int j=-4;

		
		double d1=12.33;
		double d2=-24.66;
		double d3= 100;
		
		char c1='0';
		char c2='r';
		

		boolean b1=true;
	

		String s="Utkarsh Trehan";
		

		float f=2.5f;
		

		System.out.println(f+i+d1+s+c1+b1);
		System.out.println(f+i+d1+j+s+c1+b1+(d3+i
				));
		
		System.out.println(d3>i);
		
		if(d3>i & d3>d1) {
			System.out.println(d3);
		}
		else if(i>d1) {
			System.out.println(i);
		}
		else {
			System.out.println(d1);
		}
	}

}

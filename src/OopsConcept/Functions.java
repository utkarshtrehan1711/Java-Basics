package OopsConcept;

public class Functions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Functions obj=new Functions();
		obj.test();
		int d=obj.sum();
		System.out.println("Sum of a +b =" +d);
		String e=obj.sentence();
		System.out.println("" +e);
		int z=obj.sub(56,32);
		System.out.println("Subtract " +z);
		
		int mul=multiply(23, 28, 90);
		System.out.println("Multiplication " +mul);
		Functions.multi(29, "Utkarsh");
	}
	
	public void test() {
		
		System.out.println("Test");
	}
	
public int sum() {
		
		System.out.println("sum");
		int a=10;
		int b=20;
		int c=a+b;
		return c;
	}

public String sentence() {
	
	String s="Utkarsh";
	return s;
}

public int sub(int x,int y) {
	
	int z=x-y;
	return z;
}

public static int multiply(int x,int y,int z) {
	
	int m=x*y*z;
	return m;
}

public static void multi(int x,String z) {
	
	System.out.print("age="+x);
	System.out.print(" Name="+z);
}



}

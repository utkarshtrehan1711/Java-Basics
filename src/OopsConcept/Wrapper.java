package OopsConcept;

public class Wrapper {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String x="100";
		System.out.println(x+20);
		
		int i=Integer.parseInt(x);
		System.out.println(i);
		
		String y="14.33";
		
		double d=Double.parseDouble(y);
		System.out.println(d);

		String k="true";
		boolean ch=Boolean.parseBoolean(k);
		System.out.println(ch);
		
		int j=200;
		String s=String.valueOf(j);
		System.out.println("String " +s+x);
	}

}

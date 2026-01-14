package ConstructorConcept;

public class ConstructorB extends ConstructorA  {
	
	public ConstructorB () {
		super (10);
		System.out.println("B");
	}
	
	public ConstructorB (int a ,int c) {
		super ();
		System.out.println(" B " + a + ""+c);
	}
	
	public ConstructorB (int c) {
		super(60 ,70);
		System.out.println(" B " + ""+c);
		
	}

}

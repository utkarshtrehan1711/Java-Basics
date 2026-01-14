package OopsConcept;

public class StaticAndNonStatic {
	
	String name="Utkarsh";
	static int  age=29;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		sum();
		StaticAndNonStatic.sum();
		System.out.println("Hey Age is "+age);
		
		StaticAndNonStatic obj=new StaticAndNonStatic();
		obj.mail();
	}
	
	public void mail() {
		System.out.println("Hey Mail is "+age);
	}

	
	public static void sum() {
		
		System.out.println("Hey Sum");
		StaticAndNonStatic obj=new StaticAndNonStatic();
		String s=obj.name;
		System.out.println("Hey Name is "+s);
	}
}

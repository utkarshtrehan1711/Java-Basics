package OopsConcept;

public class MethodOverloading {
	int x=67;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MethodOverloading obj=new MethodOverloading();
		obj.sum(22);
		obj.sum(22, 3.1f);
        obj.sum(44, 78);
        obj.sum(29, "Utkarsh");
        obj.sum(22, 48, 65);
        main();
	}
	
	public void sum(int x) {
		System.out.println(x);
	}
	public static void main() {
		MethodOverloading o=new MethodOverloading();
		System.out.println(o.x);
		
	}
	
public void sum(int x,int y) {
	System.out.println(x);
	System.out.println(y);
	}

public void sum(int x,float y) {
	
	System.out.println(x);
	System.out.println(y);
	
}
public void sum(int x,int y,int z) {
	System.out.println(x);
	System.out.println(y);
	System.out.println(z);
}

public void sum(int x, String s) {
	System.out.println(x);
	System.out.println(s);
}

}

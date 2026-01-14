package ConstructorConcept;

public class ConstructorwithThis {
	
	String Name;
	int age;
	String name;
	int agee;
	
	
	public ConstructorwithThis(String Name, int age) {
		
		this.Name=Name;
		this.age=age;
		
		System.out.println(Name + " "+age);
		
		name=Name;
		agee=age;
				System.out.println(Name + " "+age);
		
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConstructorwithThis obj=new ConstructorwithThis("Utkarsh", 30);
	}

}

package OopsConcept;

public class GlobalAndLocal {
	
	String Name="Utkarsh"; // non static variable
	String  name1="Trehan";
	int age =29;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		GlobalAndLocal obj=new GlobalAndLocal();
		int i=10;
System.out.println(i);
System.out.println(obj.Name);
obj.test();
	}
	public void test()
	{
		int i=10;
		int j=20;
		System.out.println(name1);	}// called as this menthod is also non sttatic

}

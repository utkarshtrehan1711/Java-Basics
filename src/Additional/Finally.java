package Additional;

public class Finally {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Finally obj=new Finally();
		obj.test1(); 
		div();

	}
	public void test1() {
		try {
			System.out.println("try");
			throw new RuntimeException("test");
		}
		catch(Exception e)
		{
			System.out.println("catch");
		}
		finally {
			System.out.println("finally");
		}
		
	}
	
	public static void div()
	{
		int i=10;
		try {
			int k=i/0;
		}
		catch (NullPointerException e) {
			System.out.println("Divide by 0");
		}
		finally {
			System.out.println("finally");
		}
	}

}

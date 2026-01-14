package OopsConceptPart2;

public class InterfaceTest {
	static int p=78;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HDFCBank obj=new HDFCBank();
		obj.credit();
		obj.debit();
		obj.loan();
		obj.transfer();
		obj.Account();
		
		//dynamic
		
		USBank obj1=new HDFCBank();
		obj1.credit();
		obj1.debit();
		obj1.loan();
		
		// dynamic for Multiple Inheritance
		
		HeadBank obj2 =new HDFCBank();
		obj2.Account();
		
		System.out.println("Balance available "+USBank.bal);
		System.out.println(HeadBank.i);
		System.out.println(p
				);

	}

}

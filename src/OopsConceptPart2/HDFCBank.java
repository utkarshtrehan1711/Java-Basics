package OopsConceptPart2;

public class HDFCBank implements USBank,HeadBank {
	public void credit() {
		System.out.println("Credit");
	}
	public void debit()
	{
		System.out.println("Debit");
	}
	public void loan() {
		System.out.println("Loan");
	}

	public void transfer() {
		System.out.println("Transfer");
	}
	public void Account() {
		System.out.println("Account Exist");
	}
	
}

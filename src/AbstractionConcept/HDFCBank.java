package AbstractionConcept;

public class HDFCBank extends Bank {

	public  void loan() {
		System.out.println(" Loan Of Child Class");
	}
	public void credit() {
		super.credit();
		System.out.println("Of Child Class");
	}
	public static void debit() {
		System.out.println("Debit Of Child Class");
	}
}

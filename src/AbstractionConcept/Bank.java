package AbstractionConcept;

public abstract class Bank {
	
	public abstract void loan();
	public void credit() {
		System.out.println("Of Abstract Class");
	}
	public static void debit() {
		System.out.println("Debit Of Abstract Class");
	}

}

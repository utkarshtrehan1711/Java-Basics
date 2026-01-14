package ConstructorConcept;

public class ConstructorConcept {
	
	
    public ConstructorConcept() {
    	System.out.println("Default");
    	
    }
    
 public ConstructorConcept(int i) {
	 System.out.println("Single "+ i);
    }
 
 public ConstructorConcept(int i,int j) {
	 System.out.println("Double "+ i + " "+j);
 }
    
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConstructorConcept obj =new ConstructorConcept();
		ConstructorConcept obj1 =new ConstructorConcept(34);
		ConstructorConcept obj2 =new ConstructorConcept(45,87);

	}

}

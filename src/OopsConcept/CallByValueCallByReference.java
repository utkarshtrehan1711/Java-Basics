package OopsConcept;

public class CallByValueCallByReference {
	
	int p;
	int q;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CallByValueCallByReference obj=new CallByValueCallByReference();
		
		int x=10;
		int y=20;
		int s=obj.sum(x, y); // call by value
		System.out.println("Sum " +s);
		
		obj.p=50;
		obj.q=60;
		obj.swap(obj);
		
		System.out.println("p is " +obj.p + " Q is "+obj.q);
		

	}
	
	public int sum(int a,int b) {
		int c=a+b;
		return c;
	}
	
	public void swap(CallByValueCallByReference t) {
		
		int temp;
		temp= t.p;
		t.p=t.q;
		t.q=temp;
		
		
	}

}

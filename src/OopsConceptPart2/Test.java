package OopsConceptPart2;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BMW obj=new BMW();
		obj.start();
		obj.diff();
		obj.stop();
		obj.refill();
		obj.engine();
		
		Car obj1=new Car();
		obj1.start();
		obj1.stop();
		obj1.refill();
		//obj1.diff();
		
		Car obj2=new BMW();
		obj2.start();
		obj2.stop();
		obj2.refill();
		

	}

}

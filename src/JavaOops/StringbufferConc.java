package JavaOops;

public class StringbufferConc {
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringBuffer sb=new StringBuffer("Hello");
		
		sb.append("World");
		System.out.println(sb);
		
		sb.insert(6,"Fish");
		System.out.println(sb);
		
		sb.replace(1, 5, "Java");
		System.out.println(sb);
		
		sb.delete(0, 3);
		System.out.println(sb);
		
		sb.reverse();
		System.out.println(sb);
		
		sb.capacity();
		System.out.println(sb.capacity());
	}

}

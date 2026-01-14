package JavaOops;

public class StringConcept {
	
	public void data(String name) {
		
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="hello My Name is Utkarsh and he is";
		System.out.println(str.charAt(1));
		
		System.out.println(str.length());
		
		System.out.println(str.indexOf('U'));		
		
		System.out.println(str.indexOf('h', 2));	// to check second h position starting from index 2,but its hardcoded.
		
		System.out.println(str.indexOf('h', str.indexOf('h')+1));
		System.out.println(str.indexOf('h', str.indexOf('h', str.indexOf('h')+1)+1));
		
		System.out.println(str.indexOf("Trehan"));	
		
		String str1="Hello My Name is Utkarsh and he is";
		String str3="  Hello Utkarsh and he is   ";
		System.out.println(str.equals(str1));
		
		System.out.println(str.equalsIgnoreCase(str1));
		
		System.out.println(str.substring(1, 8));
		
		System.out.println(str3.trim());
		System.out.println(str3.replace(" ", ""));
		
		System.out.println(str3.replace("H", "Z"));
		
		String s="Test_QA_Selenium_JAVa";
		String ss[]=s.split("_");
		for(int i=0;i<ss.length;i++) {
			System.out.println(ss[i]);
		}
		System.out.println();
		
	}

}

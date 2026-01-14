package JavaBasics;

public class Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String [] fruits= {"Orange","Apple","Pineapple","Grapes","Cherry"};

System.out.println(fruits[2]);
	
	
	//Change
	fruits[2]="Banana";
	
	System.out.println(fruits[2]);
	
	for(int i =0; i<=fruits.length-1;i++) {
		
		System.out.println(fruits[i]);
		
	}
	System.out.println("********1d Array*****");
	
	int []arr =new int [4];
	arr[0]=5;
	arr[1]=10;
	arr[2]=15;
	arr[3]=20;
	//arr[4]=25;
	
	for (int j=0;j<arr.length;j++) {
		System.out.println(arr[j]);
		
	}
	System.out.println("*******Object Array*********");
	Object obj[]=new Object [4];
	obj[0]=66;
	obj[1]="Utkarsh";
	obj[2]=4.98;
	obj[3]='t';
	
	for(int a=0;a<obj.length;a++) {
		System.out.println(obj[a]);
	}
	
	System.out.println("*******2D Array*********");
	
	int i[][]=new int [4][5];
	System.out.println("Row size " + i.length);
	System.out.println("Column size " + i[0].length);
	
	
System.out.println("*******2D Array*********");
	
	int ar[][]={{2,3,8},{5,6,7},{8,9,1}};
	for (int c=0;c<3;c++) {
		
		for (int d=0;d<3;d++) {
			System.out.println(ar[c][d]);
		}
	}
	
	
	}

}

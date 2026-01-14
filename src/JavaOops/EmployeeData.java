package JavaOops;

public class EmployeeData {
	
	private int ssn;
	private String empname;
	private int empAge;

	public int getSsn() {
		return ssn;
	}

	public void setSsn(int ssn) {
		this.ssn = ssn;
	}

	public String getEmpname() {
		return empname;
	}

	public void setEmpname(String empname) {
		this.empname = empname;
	}

	public int getEmpAge() {
		return empAge;
	}

	public void setEmpAge(int empAge) {
		this.empAge = empAge;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		EmployeeData obj=new EmployeeData();
		obj.setEmpAge(25);
		obj.setEmpname("Utkarsh");
		obj.setSsn(14378);
		
		System.out.println("Employee Name "+ obj.getEmpname());
		System.out.println("Employee Age  "+ obj.getEmpAge());
		System.out.println("Employee ID "+ obj.getSsn());
		

	}

}

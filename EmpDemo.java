package Encapsulation;

public class EmpDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e1 = new Employee();
		
		e1.inputEmpData();
		
		double as = e1.calcAnualSal();
		System.out.println("Your annual salry is "+as);
		
		e1.printEmpData();
		
		
	}

}

package Encapsulation;

import java.util.Scanner;

public class Employee {
	
	
	private int empId;
	private String empName;
	private double empMonSal;
	
	public void inputEmpData()
	{
		Scanner  sc = new Scanner(System.in);
		System.out.println("Enter your id, name, monthly dsalary");
		
		this.empId = sc.nextInt();
		this.empName = sc.next();
		this.empMonSal = sc.nextDouble();
		
	}
	
	public void printEmpData()
	{
		System.out.println("ID:"+this.empId);
		System.out.println("NAME:"+this.empName);
		System.out.println("Monthly salalry is"+this.empMonSal);
		
	}
	public double calcAnualSal()
	{
		double annsal = this.empMonSal * 12;
		return annsal;
		
	}

}


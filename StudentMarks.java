package singleDim;

import java.util.Scanner;

public class StudentMarks {
	public static void main(String[] arg)
	{
		int[] a;
		int n;
		System.out.println("Enter size of array");
		Scanner sc = new Scanner(System.in);
		n = sc.nextInt();
		a = new int[n];
		
		for(int i=0;i<a.length;i++)
		{ System.out.println("Enter your marks in course["+(i+1)+"]");
			a[i] = sc.nextInt();
		}
		
		System.out.println("Your marks");
		for(int e:a)
		{
			System.out.println("Course"+" "+e);
		}
		System.out.println("Your marks in reverse order");
		for(int i=a.length-1;i>=0;i--)
		{
			System.out.println("Course"+" "+a[i]);
		}
	}

}

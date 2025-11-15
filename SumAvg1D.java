package singleDim;

import java.util.Scanner;

public class SumAvg1D {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n,i,j;
		System.out.println("Enter size of array");
		Scanner sc = new Scanner(System.in);
		 n = sc.nextInt();  // read size of array
		
		int arr[] = new int[n];
		
		System.out.println("Enter array elements");
		
		for(i=0;i<n;i++)   //read elemnets into array
		{
			System.out.println("Enter arr[" + i +"] element");
			arr[i] = sc.nextInt();
		}
		System.out.println("Array elemnts are: ");
		for(i=0;i<arr.length;i++)
		{
			System.out.print("arr[" + i+ "] = "+arr[i] +"\t");
		}
		
		//finding sum of array elemnets
		int sum = 0 ;
		
		for(i=0;i<arr.length;i++)
		{
			sum = sum + arr[i];
		}
		double avg = sum /(double) n ;   //arr.length also instead of n
		System.out.println("\n Sum of array elemnts is "+sum);
		System.out.println("Average of array elemnts is "+avg);
		System.out.println("Added this print in gitHub, so version cahnges  for original SRC");
	}

}

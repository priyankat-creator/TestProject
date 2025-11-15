package singleDim;

import java.util.Scanner;

public class SortMeth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = readArr();
		 System.out.println("array elements befoer sorting:");
		dispArr(a);
		sortArr(a);
		
		int[] resSortedArr = sortArr(a);
		System.out.println(" array elements after sorting:");
				dispArr(resSortedArr);
	}
	public static int[] readArr()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of array:");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        return arr;
	}
	public static void dispArr(int[] a)
	{
		
        for (int i = 0; i < a.length; i++)
            System.out.print(a[i]+" ");
	}
	public static int[] sortArr(int[] a)
	{
		
        for (int i = 1; i < a.length; i++)
        {
        	for(int j=0;j<a.length-i;j++)
        	{
        		if(a[j]>a[j+1])
        		{
        			int t = a[j];
        			a[j] = a[j+1];
        			a[j+1] = t;
        		}
        	}
        }
        return a;
            
	}

}

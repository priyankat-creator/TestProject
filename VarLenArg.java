package singleDim;

//variable lebgth arguments
public class VarLenArg {
	public static void main(String[] a)
	{
		add();
		add(1);
		add(1,2);
		add(1,2,3);
	}
	public  static void add(int... a)
	{
		int sum = 0,i;
		System.out.println("Given arguments are:");
		for(int e: a)
			System.out.print(e+" ");
		for(int e:a)
			sum += e;
		System.out.println("Result="+sum);
		
		
	}

}

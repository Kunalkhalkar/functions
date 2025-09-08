/*
Fibonacci Series (n terms)


Write a function printFibonacci(int n) that prints the first n terms of the Fibonacci series.


Example: Input 5 → 0 1 1 2 3.
*/
import java.util.*;
public class fiboFun
{
	public static int fibo(int n)
	{
		if(n<=1)
		{
			return n;
		}
		return fibo(n-1)+ fibo(n-2);
	}
	
	public static void main(String x[])
	{
		
		System.out.println("Enter the value");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int res;
		for(int i = 0; i <= n; i++)
		{
			res = fibo(i);
			System.out.printf("%d\t",res);
		}
		
		
	}
}
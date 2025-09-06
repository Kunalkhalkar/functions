/*
Check Prime Number


Write a function isPrime(int n) that checks if a number is prime or not.


Use it in main() to test different inputs.
*/
import java.util.*;
public class PrimeFun
{
	public static boolean isPrime(int p)
	{
		boolean flag = true;
		for(int i = 2; i<p; i++)
		{
			if(p % i == 0)
			{flag = false;
			return flag;
			}
		}
			return flag;
			
	}
	
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number to check the prime");
		int n = sc.nextInt();
		boolean prime = isPrime(n);
		System.out.println(prime);
	}
}
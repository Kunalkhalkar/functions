//Write a program to check whether a given number is prime using recursion.
import java.util.*;
public class checkPrime
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int n = sc.nextInt();
		boolean res = isPrime(n, 2);
		System.out.println(res);
	}
	public static boolean isPrime(int n, int i)
	{
		if(n >=1 && n<=2)
			return true;
		
		if(n % i == 0)
			return false;
		
		if(i * i > n)
			return true;
		
		return isPrime(n, i+1);
	}
}
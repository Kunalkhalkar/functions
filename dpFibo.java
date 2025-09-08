// fibonacci using dynamic programming (memoization technique)
import java.util.*;
public class dpFibo
{
	public static void main(String x[])
	{	
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number to calculate fibonacci");
		int n = sc.nextInt();
		int memo[] = new int[n+1];
		Arrays.fill(memo, -1); //[-1, -1, -1, -1, n...]
		for(int i=0; i<n; i++)
		{
			int res = fibo(i, memo);
			System.out.printf("%d\t",res);
		}
		
	}
	public static int fibo(int n, int memo[])
	{
		if(n<=1)
		{
			memo[n] = n;
			return n;
		}
		
		if(memo[n] != -1)
			return memo[n];
		
		memo[n] = fibo(n-1, memo) + fibo(n-2, memo);
			return memo[n];
		
	}
}
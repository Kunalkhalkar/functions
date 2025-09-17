//Write a program to print numbers from n down to 1 using recursion.
import java.util.*;
public class revPrint
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of n and target");
		int n = sc.nextInt();
		int t = sc.nextInt();
		int res = printInt(n, t);
		System.out.println(res);
	}
	public static int printInt(int n, int t)
	{
		if (n < t)
		{
			if(n==t)
			{
				return n;
			}
			System.out.println(n);
			return printInt(n+1, t);
		}		
		
		if(n == t)
		{
			return n;
		}
		System.out.println(n);
		return printInt(n-1, t);
	}
}



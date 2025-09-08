//Write a function to find the LCM of two numbers using HCF.
import java.util.*;
public class lcm
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of a and b");
		int a = sc.nextInt();
		int b = sc.nextInt();
		System.out.printf("%d",lcm(a, b));
	}
	
	public static int lcm(int n, int p)
	{
		int max =n;
		if(p > n)
		max = p;
		for(int i = 2; i<=max/2; i++)
			if(n % i ==0 && p % i == 0)
			{
				return i;
			}
			return 1;
	}
}


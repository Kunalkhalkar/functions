//function practice fibonacci using function recursion
import java.util.*;
public class fibb 
{
	
	public static int fibo(int n)
	{
		
		if(n<=1)
			return n;
		
	
		return fibo(n - 1) + fibo(n-2);
		
		
	}
	
	
	public static void main(String x[])
	{
		int n = 5;
		int res = 0;
		for(int i = 0; i<= n; i++)
		{
			res = fibo(i);
			System.out.print(res+"\t");
		}
	}
	
	
}
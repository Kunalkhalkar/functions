//Write a function to find the GCD (HCF) of two numbers.
import java.util.*;
public class hcffun
{
	public static void main(String x[])
	{
		System.out.println(hcf(1, 2));
	}
	public static int hcf(int a, int b)
	{
		int max = b,hcf =1 ;
 		if(a > b)
			max = a;
		
	for(int i = 1; i<=max/2; i++)
	{
		
		if(a % i == 0 && b % i ==0)
		{
			hcf = i;
		}
	}
	
	return hcf;
	}
}
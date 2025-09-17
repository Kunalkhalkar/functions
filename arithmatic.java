//18. Write a program to calculate the nth term of an arithmetic series using recursion.
//a, a + d, a + 2d, a + 3d, ..., a + (n - 1)d

import java.util.*;
public class arithmatic
{
	public static void main(String x[])
	{
		
	}
	public static int nthPrint(int a, int d, int nthTerm)
	{
		if(a==0)
		{
			return nthTerm;
		}
		return nthPrint(a-1, d-1, (a + d*(a-1)));
	}
}
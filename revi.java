//Write a program to reverse a given number using recursion.


import java.util.*;
public class revi
{
	public static void main(String x[])
	{
		int ans = revNum(144, 0);
		System.out.println("reverse is "+ ans);
	}
	public static int revNum(int n, int rev)
	{
		if(n == 0)
			return rev;
		int digit = n%10;
		rev = digit + rev *10;
		return revNum(n/10, rev);
	}
}
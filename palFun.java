/*
Palindrome Check (Number or String)


Write a function isPalindrome(int n) that checks whether a number is palindrome or not.


Example: Input 121 → true.
*/
import java.util.*;
public class palFun	
{
	public static void main(String x[])
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the value to check the palindrome");
		int n = sc.nextInt();
		boolean res = isPalindrome(n);
		System.out.println(res);
	}
	public static boolean isPalindrome(int n)
	{
		int temp = n, digit, res = 0;
		while(n != 0)
		{
			digit = n%10;
			res =res * 10 + digit;
			n/=10;
		}
		if(temp == res)
		{
			return true;
		}
		
		return false;
	}
}
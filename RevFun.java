/*
Reverse a Number


Write a function reverseNumber(int n) that returns the reverse of a given number.


Example: Input 456 → Output: 654.
*/
import java.util.*;
public class RevFun
{
	public static int reverseNum(int n)
	{
		int rev= 0,digit;
		while(n != 0)
		{
			digit = n%10;
			rev = rev * 10 + digit;
			n/=10;
		}		
		return rev;
	}
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number you want to reverse");
		int n = sc.nextInt();
		int rev = reverseNum(n);
		System.out.println(rev +" is reverse");
	}
}
/*
Write a function to find the reverse of a number.
*/
import java.util.*;
public class reverseFun
{
	public static void main(String c[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int y = sc.nextInt();
		int res = rev(y);
		System.out.println(res);
		
	}
	
	public static int rev(int n)
	{
		int rev = 0;
		int digit;
		
		while(n != 0)
		{
			digit = n%10;
			rev = rev * 10 + digit;
			n/=10;
		}
		return rev;
	}
}

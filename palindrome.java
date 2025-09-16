//wap function recursion to check palindrome 
import java.util.*;
public class palindrome
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		int res = isPal(n, 0);
		if(res == n){
		System.out.println("palindrome number ");
		}
		else
		{
		System.out.println("not a palindrome number ");
			
		}
	}
	public static int isPal(int n, int rev)
	{
		int digit, temp = n;
		if(n == 0)
		{
			
				return rev;
		}
		digit = n%10;
		rev = digit + rev * 10;
		
		//System.out.println(rev);
		return isPal(n/10, rev);
		
	}
}
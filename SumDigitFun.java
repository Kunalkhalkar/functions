/*


Sum of Digits


Write a function sumOfDigits(int n) that calculates and returns the sum of digits of a given number.


Example: Input 123 → Output: 6.
*/
import java.util.*;
public class SumDigitFun
{
	public static int sumOfDigits(int n)
	{	int sum = 0;
		while(n!=0)
		{
			sum += (n%10);
			n/=10;
		}
		return sum;
	}
	
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number to calculate addition of number");
		int n = sc.nextInt();
		int res = sumOfDigits(n);
		System.out.println(res + " is the addition");
	}
}
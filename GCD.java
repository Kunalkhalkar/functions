//Write a program to find the greatest common divisor (GCD) of two numbers using recursion.
import java.util.*;
public class GCD
{
	public static void main(String x[])
	{
		
	}
	
	public static int Gcd(int a, int b)
	{
		int max = a;
		if(b > max)
		{
			max = b;
		}
		
	}
}

/*public class GCDUsingRecursion {
    // Recursive method to find GCD
    public static int findGCD(int a, int b) {
        if (b == 0) {
            return a; // Base case: when b becomes 0
        }
        return findGCD(b, a % b); // Recursive call
    }

    public static void main(String[] args) {
        int num1 = 56, num2 = 98; // Example numbers
        int gcd = findGCD(num1, num2);
        System.out.println("The GCD of " + num1 + " and " + num2 + " is: " + gcd);
    }
}
code on google
*/
/*
Write a program to calculate the nth triangular number using recursion.
Tn = n (n+1)/2.
*/
import java.util.*;
public class triangular
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number upto you want to print triangular");
		int n= sc.nextInt();
		int res = findTriangular(n, 1, 1);
		System.out.println(res);
	}
	public static int findTriangular(int n, int number, int count)
	{
		if(count == n)
			return count*(count +1)/2;
		
		System.out.println(number);
		
		number = count * (count+1)/2;
		return findTriangular(n, number, count+1);
	}
}
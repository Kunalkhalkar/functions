//functions practice
import java.util.*;
public class fun4
{
	
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int square = square(n);
		int cube = cube(n);
		System.out.println(square+" "+cube);
	}
	
	public static int square(int n)
	{
		int square = n*n;
		return square;
	}
	
	public static int cube(int n)
	{
		int cube = n*n*n;
		return cube;		
	}
	
	
}	

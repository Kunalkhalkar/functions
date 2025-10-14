//Write a program to calculate the power of a number (x^n) using recursion.
imo
public class power 
{
	public static void main(String x[])
	{
		int power = getPower(10, 3);
		System.out.println(power);
	}
	
	public static int getPower(int base, int index)
	{
		if(index == 1)
		{
			return base;
		}
		if(index <=0)
		{
			return 1;
		}
		return base * getPower(base, index-1);
	}
}
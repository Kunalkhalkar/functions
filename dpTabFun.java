//fibonacci using tabulation technique
import java.util.*;
public class dpTabFun
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of n");
		int n = sc.nextInt();
		int tab[] = new int[n+1];
		tab[0] = 0;
		tab[1] = 1;
		System.out.printf("%d\t%d\t",tab[0], tab[1]);
		for(int i = 2; i<=n; i++)
		{
			tab[i] = tab[i-1] + tab[i-2];
			System.out.printf("%d\t",tab[i]);
		}
	}
	
}

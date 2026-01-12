
import java.util.Scanner;
class TribonacciSeries 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the term series..");
		int n = sc.nextInt();
		int a = 0;
		int b = 1;
		int c = 1;
		int d = 0;

		for (int i = 1;i<=n;i++)
		{
			System.out.println(a);
			d= a + b + c;
			a = b;
			b = c;
			c = d;
		}
	}
}

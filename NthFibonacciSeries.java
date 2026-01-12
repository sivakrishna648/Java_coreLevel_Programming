
import java.util.Scanner;
class NthFibonacciSeries 
{
	public static void main(String[] args) 
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Nth term..");
		int n = sc.nextInt();
		int a = 0;
		int b = 1;
		int c = 0;
		
			for (int j = 1;j<n;j++)
			{
				c= a + b;
				a = b;
				b = c;
			}
			System.out.println(a);

		}
	}

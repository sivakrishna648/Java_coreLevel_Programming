
import java.util.Scanner;
class SumofFactors 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter value: ");
		int s = sc.nextInt();
	   
	    int sum = 0;
		for (int i = 1;i<=s;i++)
		{
			if (s%i==0)
			{
				sum = sum+i;
			}
		}
		System.out.println("The sum of Factors are"+s+"=" + sum);
	}
}

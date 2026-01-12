import java.util.Scanner;
class SumofEvenNumbers 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your m value: ");
		int m = sc.nextInt();
		System.out.print("Enter your n value: ");
		int n = sc.nextInt();
		 
		int sum = 0;

		for (int i = m;i<=n;i++)
		{
			if (i%2==0)
			{
				sum = sum+i;
			}
		}
		System.out.println("The Sum of Even numbers in the range of"+m+"to"+n+"=" +sum);
	}
}

import java.util.Scanner;
class sumof_the_factorial_of_the_Prime 
{
	public static void sumofFactPrime(int num) 
	{
		int sum = 0;
		while (num>0)
		{
			int ld = num%10;
			if(checkprime(ld))
			{
				int fact = 1;
				for (int i = 1;i<=ld;i++)
				{
					fact = fact * i;
				}
				sum = sum + fact;
			}
			num = num/10;
		}
		System.out.println("Sum of the factorial y"+sum);
	}
	public static boolean checkprime(int ld)
	{
		int count = 0;
		for (int i = 1;i<=ld;i++)
		{
			if (ld%i==0)
			count++;
		}
		return count == 2;
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		sumofFactPrime(num);

	}
}

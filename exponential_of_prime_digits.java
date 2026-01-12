import java.util.Scanner;
class exponential_of_prime_digits 
{
	public static int countofdigits(int num)
	{
		int count = 0;
		while (num>0)
		{
		  num = num/10;
		  count++;
		}
		return count;
	}
	public static boolean isprime(int n)
	{
		if (n<=1)
		{
			return false;
		}
		for (int i = 2;i<n;i++)
		{
			if (n%i==0)
			{
				return false;
			}
		}
		return true;
	}
	public static int primedigits(int count,int num)
	{
		int sum = 0;
		while (num>0)
		{
			int expo = 1;
			int ld = num%10;
			if (isprime(ld))
			{
				for (int i = 1;i<=count;i++)
				{
					expo = expo * ld;
				}
				sum = sum + expo;
			}
			num = num/10;
		}
		return sum;
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any Number..");
		int num = sc.nextInt();
		int count = countofdigits(num);
		System.out.println("count of digits "+count);
		int sum = primedigits(count,num);
		System.out.println("sum of exponential of prime digits "+sum);
	}
}
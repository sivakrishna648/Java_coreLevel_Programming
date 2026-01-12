import java.util.Scanner;
class sumof_exponential_power_factorial_sum_factorialisprime 
{
	public static int count(int num) 
	{
		int count = 0;
		while (num>0)
		{
			num = num/10;
			count++;
		}
		return count;
	}
	public static int sumofexponential(int num,int count)
	{
		int sum = 0;
		while (num>0)
		{
			int fact = 1;
			int ld = num%10;
			for (int i = 1;i<=count;i++)
			{
				fact = fact * ld;
			}
			sum = sum+fact;
			num = num/10;
		}
		return sum;
	}
	public static int factorial(int sum)
	{
		int prod = 1;
		for (int i = 1;i<=sum;i++)
		{
			prod = prod * i;
		}
		return prod;
	}
	public static boolean checkprime(int prod)
	{
		int countprime = 0;
		for (int i=1;i<=prod;i++)
		{
			if (prod%i==0)
				countprime++;
		}
		   return countprime == 2 ;

	}

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		int count = count(num);
		System.out.println("count of digits "+count);
		int sum = sumofexponential(num,count);
        System.out.println("sum of digits "+sum);
		int fact = factorial(sum);
		System.out.println("factorial of digits "+fact);
		boolean isprime = checkprime(fact);
		if (isprime)
		{
			System.out.println(fact+ " is a prime number");
		}
		else
		{
			System.out.println(fact+ " is not a prime number");
		}
	}
}

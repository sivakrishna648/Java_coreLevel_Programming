import java.util.Scanner;
class twistedprime 
{
	public static boolean checkprime(int num)
	{
		int count = 0;
			for (int i = 1;i<=num;i++)
			{
				if (num%i == 0)
					count++;
			}
			return count ==2;
	}
	public static void revprime(int num)
	{
		int rev = 0;
		int temp = num;
		while (num>0)
		{
			int ld = num%10;
			rev = rev * 10 + ld;
			num = num/10;
		}
		if (checkprime(rev))
		{
			System.out.println(rev+ " is a rev prime");
            System.out.println(temp+ " is a Twisted prime");
		}
			else
		{
				System.out.println(rev+ " is not a rev prime");
                System.out.println(temp+ " is not a Twisted prime");
			}
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter any number...");
		int num =  sc.nextInt();
		boolean prime =  checkprime(num);
		if (checkprime(num))
		{
			System.out.println(num+" is a prime");
			revprime(num);

		}
			else
		{
				System.out.println(num+" is not a prime");
			}
	}
}

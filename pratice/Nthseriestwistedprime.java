import java.util.Scanner;
class Nthseriestwistedprime 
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
	public static int revprime(int num)
	{
		int rev = 0;
		int temp = num;
		while (num>0)
		{
			int ld = num%10;
			rev = rev * 10 + ld;
			num = num/10;
		}
		return rev;
		
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter any number...");
		int n =  sc.nextInt();
		int countTwistedprime = 0;
		for (int i = 1; ;i++)
		{
			int num = i;
		boolean prime =  checkprime(num);
		if (checkprime(num))
		{
			System.out.print(num+" ");
			revprime(num);
			countTwistedprime++;

		}
		if (countTwistedprime == n)
		{
			break;
		}
		}
		System.out.println();
	}
}

import java.util.Scanner;
class NthMegaPrimeNumber 
{
	public static boolean checkprime(int num)
	{
		int count = 0;
		for (int i = 1;i<=num;i++)
		{
			if (num%i == 0)
			{
				count++;
			}
		}
		return count == 2;
	}
	public static boolean lastdigitisprime(int num)
	{
		int temp1 = num;
		if (checkprime(num))
		{
			while (num>0)
			{
				int ld = num%10;
				if (!checkprime(ld))
				{
					return false;
				}
				num = num/10;
			}
			return num == 0;
		}
			else{
				return false;
			}
		
		
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number");
		int n = sc.nextInt();
		int countMegaprime = 0;
		for (int i = 1; ;i++)
		{
			int num = i;

		if (lastdigitisprime(num))
		{
			countMegaprime++;
		}
		if (countMegaprime == n)
		{
			System.out.println(num);
			break;
		}
		
		}
	}
}

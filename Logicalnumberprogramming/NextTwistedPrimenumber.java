
import java.util.Scanner;
class NextTwistedPrimenumber 
{
	public static boolean checkprime(int n)
	{
		int count = 0;
		for (int i = 1;i<=n;i++)
		{
			if (n%i==0)
			count++;
		}
		return count == 2;
	}

	public static int revprime(int n)
	{
		int rev= 0;
		while (n>0)
		{
			int ld = n%10;
			rev = rev * 10 + ld;
			n = n/10;
		}
		return rev;

	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter any number..");
		int num = sc.nextInt();
		for (int i = num+1; ;i++)
		{
			int n = i;

			if(checkprime(n))
			{
				int reverse = revprime(n);
				if (checkprime(reverse))
				{
					System.out.println(n+ "is a next twisted primenumber"+num);
					break;
				}
			}
	
		}
	}
}

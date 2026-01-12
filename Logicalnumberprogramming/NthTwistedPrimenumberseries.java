
import java.util.Scanner;
class NthTwistedPrimenumberseries 
{
	public static boolean checkprime(int num)
	{
	   int count = 0;
	   for (int i = 1;i<=num;i++)
	   {
		   if(num%i == 0)
			   count++;
	   }
	   return count == 2;
   }
   public static int revprime(int num)
	{
	   int rev= 0;
	   while (num>0)
	   {
		   int ld = num%10;
		   rev = (rev*10) + ld;
		   num = num/10;
	   }
	   return rev;
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter the n term value..");
		int n = sc.nextInt();
		int countTwistedprime = 0;

		for (int i = 1; ;i++)
		{
			int num = i;
			if(checkprime(num))
			{
				int reverse = revprime(num);
				if (checkprime(reverse))
				{
					countTwistedprime++;

				}
			}


			if (countTwistedprime == n)
			{
				System.out.print(num+ " ");
			  break;
			}
		}
		System.out.println();
	}
}

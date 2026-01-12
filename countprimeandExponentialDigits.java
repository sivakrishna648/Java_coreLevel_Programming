import java.util.Scanner;
class countprimeandExponentialDigits 
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		int temp = num;
		int count = 0;
		while (num>0)
		{
			int ld = num%10;
			int countf = 0;
			for (int i = 1;i<=ld;i++)
			{
				if (ld%i==0)
					countf++;
			}
			  if (countf==2)
			  {
				  count++;
			  }
			  num = num/10;

		}
	System.out.println("The no.of prime Digits :- "+count);
		   while (temp>0)
		   {
			   int expo = 1;
			   int ld = temp%10;
			   for (int i = 1;i<=ld;i++)
			   {
				   expo = ld*i;
			   }
			    temp = temp/10;
				System.out.println(ld+"power of "+count+"=" +expo);
		   }
	}
}
	

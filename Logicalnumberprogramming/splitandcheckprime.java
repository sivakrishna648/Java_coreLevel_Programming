import java.util.Scanner;
class splitandcheckprime 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number..");
		int num = sc.nextInt();
		int temp = num;
		if (num>=1000)
		{
			int count = 0;
			int sum = 0;
			int second = 0;
			while (temp>0)
			{
				temp = temp/10;
				count++;
			}
			int div = 1;
			for (int i = 1;i<=count/2;i++)
			{
				div = div * 10;
			}
            second = num%div;
			System.out.println("second half:- "+second);
			num = num/div;
			System.out.println("Frist half:- "+num);
            int rev = 0;
			while (second>0)
			{
				int ld = second%10;
				rev = rev * 10 + ld;
				second = second/10;
			}
			System.out.println(rev+ " rev of the Frist Half..");
            int rev1 = 0;
			while (num>0)
			{
				int ld = num%10;
				rev1 = rev1 * 10 + ld;
				num = num/10;
			}
			 System.out.println(rev1+ " rev of the second Half..");
			 sum = rev + rev1;
			 System.out.println("sum of revfristhalf and revsecondhalf " +sum);

			 int countp = 0;
             for (int j = 1;j<=sum;j++)
             {
				 if (num%j == 0)
					 countp++;

			 }
				 if (countp==2)
				 {
					 System.out.println(sum+" is a primenumber");
				 }
				  else
				 {
                       System.out.println(sum+" is not a primenumber"); 
				  }
		}
		else
		{
			System.out.println("number is invalid..");
		}
	}
}

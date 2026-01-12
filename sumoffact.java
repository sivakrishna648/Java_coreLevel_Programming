import java.util.Scanner;
class sumoffact 
{
   public static void factorial(int num)
	{
	   int sum = 0;
	   while (num>0)
	   {
		   int expo = 1;
		   int ld = num%10;
		   if (checkprime(ld))
		   {
			   for (int i = 1;i<=ld;i++)
		   {
              expo = expo * i;
		   }
		   sum = sum + expo;
		   }
		   num = num/10;
	   }
	   System.out.println(sum);
   }
   public static boolean checkprime(int ld)
	{
	   int count = 0;
	   for (int i = 1;i<=ld;i++)
	   {
		   if (ld%i==0)
		   {
			   count++;
		   }
	   }
	   return count==2;
   }
   public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number...");
		int num = sc.nextInt();
		factorial(num);

	}
}

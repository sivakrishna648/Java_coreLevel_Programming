import java.util.Scanner;
class countprime 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number");
		int num = sc.nextInt();
		int count = 0;
         while (num>0)
         {
			 int countf = 0;
			 int ld = num%10;
   
		    for (int i = 1;i<=ld;i++)
		{
			if (ld%i==0)
				countf++;
		}
		if (countf == 2)
			{
			  count++;
			}
			num = num/10;
	}
	System.out.println(count);
	}
}

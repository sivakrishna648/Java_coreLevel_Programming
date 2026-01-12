import java.util.Scanner;
class LoopingCondition 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter any number: ");
		int num = sc.nextInt();
		while (num>0)
		{
			int ld = num%10;
			for (int i = 1;i<=ld;i++)
			{
				if (ld%i==0)
				{
					System.out.println("The factors "+i);
				}
			}
			 num = num/10; 
		}
	}
}

import java.util.Scanner;
class Hcfofthreenumbers 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num1..");
		int num1 = sc.nextInt();
		System.out.println("Enter num2..");
		int num2 = sc.nextInt();
		System.out.println("Enter num3..");
		int num3 = sc.nextInt();
		int sm = 0;
		if(num1<=num2)
		{
			sm = num1;
		}
		else if(num2<=num3)
		{
			sm = num2;
		}
		else
		{
			sm = num3;
		}
		int hcf = 0;
		for (int i = 1;i<=sm;i++)
		{
			if (num1%i==0 && num2%i==0 && num3%i==0)
			{
				hcf = i;
			}
		}
		System.out.println("Highest common factors of " +num1+ " and " +num2+ " and " +num3+ " = "+hcf);
	}
}

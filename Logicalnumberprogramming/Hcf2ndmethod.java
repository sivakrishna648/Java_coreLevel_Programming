import java.util.Scanner;
class Hcf2ndmethod
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num1...");
		int num1 = sc.nextInt();
		System.out.println("Enter num2...");
		int num2 = sc.nextInt();
		int sm = 0;

		if(num1<=num2)
		{
			sm = num1;
		}
		else
		{
			sm = num2;
		}
		int hcf = 0;
		for (int i = sm;i>=1;i--)
		{
			if (num1%i==0 && num2%i==0)
			{
				hcf = i;
				break;
			}
	
		}
		System.out.println("highest common factor of"+num1+"and"+num2+" = "+hcf);
		
		
	}
}

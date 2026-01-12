import java.util.Scanner;
class Countofdigitsandexponential 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		int count = 0;
		int temp = num;
		while (num>0)
		{
			num = num/10;
			count++;
		}

			while (temp>0)
		{   
				int expo = 1;
			   int ld = temp%10;
			   for (int i = 1;i<=count;i++)
			{
				expo = expo*ld;
			}
			System.out.println(expo);
			temp = temp/10;
		}
	}
}

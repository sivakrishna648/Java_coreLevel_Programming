import java.util.Scanner;
class XylemandPhloem 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number...");
		int num = sc.nextInt();
		int temp = num;
		int sum = 0;
		int sumex = 0;
		int lastdigit = num%10;
		num = num/10;
		

		if (num>99)
		{
			while (num>9)
		{
			int ld = num%10;
			sum = sum + ld;
			num = num/10;
		}
		System.out.println("sum of mean digits"+sum);
		sumex = lastdigit + num;
		System.out.println("sum of extreme digits"+sumex);
		if (sum == sumex)
		{
           System.out.println(temp+"it is a xylem number.");
		}
		else
			{
			System.out.println(temp+"it is a pholem number.");
		}

		}
		else{
                 System.out.println(temp+"either xylem nor pholem");
		}
	}
}

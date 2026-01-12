import java.util.Scanner;
class LargestprimeNumber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number");
		int num = sc.nextInt();
		int largest = 0;
		while (num>0)
		{
			int ld = num%10;
			if (ld == 2 || ld == 3|| ld == 5 || ld == 7)
			{
				if (ld>largest)
				{
					largest  = ld;
				}
			}
			num = num/10;
		}
		System.out.println(" Largest prime Number is "+largest);
	}
}

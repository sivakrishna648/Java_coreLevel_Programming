
import java.util.Scanner;
class MagicNumber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		while (true)
		{
		   int sum = 0;
		  while (num>0)
		 {
			int ld = num%10;
			sum = sum + ld;
			num = num/10;
		 }
		num = sum;
		if (num<=9)
			break;
		}
		if (num == 1)
		{
			System.out.println("magic number");
		}
		else
		{
           System.out.println("is not a magic number");
		}
	}
}

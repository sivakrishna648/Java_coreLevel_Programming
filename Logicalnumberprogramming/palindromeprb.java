
import java.util.Scanner;
class palindromeprb 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int num = sc.nextInt();
		int temp = num;
		int temp1 = num;
		int count = 0;
		while (num>0)
		{
			num = num/10;
			count++;
		}
		if (count%2==0)
		{
			int rev = 0;
			temp = temp1;
			while (temp>0)
			{
				int ld = temp%10;
				rev = rev * 10 + ld;
				temp = temp/10;
			}
			if (temp1 == rev)
			{
				System.out.println(" is a palindrome number.");
			}
				else
			{
					System.out.println(" is a palindrome number.");
			}
            int t = temp1;
			int second = 0;
			int countf = 0;

			while (t>0)
			{
				t = t/10;
				countf++;

			}
			int div = 1;
			for (int i = 1;i<=countf/2;i++)
			{
				div = div * 10;
			}
			second = temp1%div;
			System.out.println(second);
			temp1 = temp1/div;
            System.out.println(temp1);

			int sum = second + temp1;
			System.out.println(sum+ " is a palindrome number");
		}
		else
		{
			System.out.println(" ...inValid Number...");
		}
	}
}

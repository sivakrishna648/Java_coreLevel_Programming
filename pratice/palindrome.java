
import java.util.Scanner;
class palindrome 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number");
		int num = sc.nextInt();
		int temp = num;
		int rev = 0;
		while (num>0)
		{
			int ld = num%10;
			rev = rev *10 + ld;
			num = num/10;
		}
			if (temp == rev)
			{
				System.out.println(temp+" is a palindrome number ");
			}
			else
		{
             System.out.println(temp+" is not a palindrome number ");
			}

	}
}

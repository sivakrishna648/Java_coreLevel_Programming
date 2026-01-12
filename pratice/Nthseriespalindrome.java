
import java.util.Scanner;
class Nthseriespalindrome 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter any number..");
		int n = sc.nextInt();
		int countpalindrome = 0;
		for (int i = 1; ;i++)
		{
			int num = i;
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
				System.out.print(temp+" ");
				countpalindrome++;
				
			}
			if (countpalindrome == n)
			{
				break;
			}
		}
           System.out.println();
	}
}


import java.util.Scanner;
class PrimePalindrome 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int n = sc.nextInt();
		for (int i = n; ;i++)
		{
			int num = i;
			int temp = i;

          int count = 0;
		for (int j = 1;j<=temp;j++)
		{
			if (temp%j == 0)
			{
				count++;
			}
		}
		if (count == 2)
		{
          int rev = 0;
			while (temp>0)
			{
				int ld = temp%10;
				rev = rev * 10 + ld;
				temp = temp/10;
			}
            if (rev == i)
			{
				System.out.println(i+ " ");
				break;
			}
		}
		}
	}
}

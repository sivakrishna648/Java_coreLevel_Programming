
import java.util.Scanner;
class NextHarshadNumber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		for (int i = num+1; ;i++)
		{
			int n = i;
			int sum = 0;
			int temp = i;

			while (n>0)
			{
				int ld = n%10;
				sum = sum + ld;
				n = n/10;
			}
			if(temp%sum == 0)
			{
				System.out.println(temp+" is a next harshad number"+num);
				break;
			}
		}
	}
}

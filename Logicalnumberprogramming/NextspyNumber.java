
import java.util.Scanner;
class NextspyNumber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any nubmber");
		int num = sc.nextInt();
		for (int i = num+1; ;i++)
		{
			int n = i;
			int temp = i;
			int sum = 0;
		    int prod = 1;
			while (n>0)
			{
				int ld = n%10;
				sum = sum + ld;
				prod = prod * ld;
				n = n/10;
			}
			if(sum == prod)
			{
				System.out.println(i+"the next spy number is "+temp);
				break;
			}
		}
		
	}
}

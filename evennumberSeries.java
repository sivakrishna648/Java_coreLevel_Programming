
import java.util.Scanner;
class evennumberSeries 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of even numbers..");
		int n = sc.nextInt();
		int count = 0;
		for (int i = 1; ;i++)
		{
			int num = i;
			if(num%2==0)
			{
				count++;
				System.out.print(num+ " ");
			}
			if (count==n)
		{
			break;
		}

		}
		
		System.out.println();
	}
}

/*
	a 1 b 2
	a 3 b 4
	a 5 b 6
	a 7 b 8
*/
import java.util.Scanner;
class NumberPattern18 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		System.out.println("Enter the no.of col's ");
		int col = sc.nextInt();
		int num = 1;
		for (int i = 1;i<=row;i++)
		{
			char ch = 'a';
			for (int j = 1;j<=col;j++)
			{
				if (j%2==0)
				{
					System.out.print(num + " ");
					num++;
				}
				else
				{
					System.out.print(ch + " ");
					ch++;
				}
			}
			System.out.println();
		}

	}
}
//row out side the innerloop
//col in side the innerloop

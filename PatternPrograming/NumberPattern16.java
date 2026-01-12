/*
	1 1 1 1
	a a a a
	2 2 2 2
	b b b b
*/

import java.util.Scanner;
class NumberPattern16 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		System.out.println("Enter the no.of col's ");
		int col = sc.nextInt();
		int num = 1;
		char ch = 'a';
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=col;j++)
			{
				if (i%2==0)
				{
					System.out.print(ch + " ");
				}
				else
				{
					System.out.print(num + " ");
				}
	
			}
			if (i%2==0)
			{
				ch++;
			}
			else
			{
				num++;
			}
			System.out.println();
		}

	}
}

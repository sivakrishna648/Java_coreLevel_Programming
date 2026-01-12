/* 
	a b c d
	1 2 3 4
	e f g h
	5 6 7 8
*/

import java.util.Scanner;
class NumberPattern14 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		System.out.println("Enter the no.of col's ");
		int col = sc.nextInt();
		int num = 1;
		char ch  = 'a';
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=col;j++)
			{
				if (i%2==0)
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


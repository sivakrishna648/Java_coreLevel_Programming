/*
	a 1 a 1 a
	b 2 b 2 b
	c 3 c 3 c
	d 4 d 4 d
	e 5 e 5 e
*/

import java.util.Scanner;
class numberPattern13
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		System.out.println("Enter the no.of col's ");
		int col = sc.nextInt();
		char ch = 'a';
		int num = 1;
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=col;j++)
			{
				if (j%2==0)
				{
					System.out.print( num + " ");
				}
				else{
					System.out.print(ch + " ");
				}
			}
			num++;
			ch++;
			System.out.println();
		}

	}
}

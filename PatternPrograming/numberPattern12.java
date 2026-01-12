//output
/*
     a b c d e
     1 2 3 4 5
	 a b c d e
	 1 2 3 4 5
	 a b c d e
*/

import java.util.Scanner;
class numberPattern12 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		System.out.println("Enter the no.of col's ");
		int col = sc.nextInt();
		for (int i = 1;i<=row;i++)
		{
			char ch = 'a';
			for (int j = 1;j<=col;j++)
			{
				if (i%2==0)
				{
					System.out.print(j + " ");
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


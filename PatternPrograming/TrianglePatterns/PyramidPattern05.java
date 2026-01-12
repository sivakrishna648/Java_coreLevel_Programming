/*
					1
				  a b c
				1 2 3 4 5
			  a b c d e f g
			1 2 3 4 5 6 7 8 9
*/

import java.util.Scanner;
class PyramidPattern05
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		int alpha = 1;
		int space = row-1;

		for (int i = 1;i<=row;i++)
		{
			char ch = 'a';
		    int num = 1;
			for (int j = 1;j<=space;j++)
			{
                 System.out.print(" " + " ");
			}
			for (int k = 1;k<=alpha;k++)
			{
				if (i%2==0)
				{
					System.out.print(ch + " ");
					ch++;
				}
				else
				{
					System.out.print(num + " ");
					num++;
				}
			}
			alpha = alpha + 2;
			space--;
			System.out.println();
		}
	}
}
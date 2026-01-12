/*
			a
			b c
			d e f
			g h i j
*/

import java.util.Scanner;
class TriangleNumberPattern6 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		char ch = 'a';
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=i;j++)
			{
              System.out.print(ch + " ");
			  ch++;
			}
			System.out.println();
		}
	}
}

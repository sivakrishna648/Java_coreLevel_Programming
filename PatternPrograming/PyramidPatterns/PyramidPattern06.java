/*
					a
				  b c d
				e f g h i
			  j k l m n o p
			q r s t u v w x y
*/

import java.util.Scanner;
class PyramidPattern06
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		int alpha = 1;
		int space = row-1;
		char ch = 'a';

		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=space;j++)
			{
                 System.out.print(" " + " ");
			}
			for (int k = 1;k<=alpha;k++)
			{
				
					System.out.print(ch + " ");
					ch++;
			}
			alpha = alpha + 2;
			space--;
			System.out.println();
		}
	}
}
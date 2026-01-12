/*

			1 2 3 4 3 2 1
			  1 2 3 2 1
				1 2 1
				  1
				1 2 1
			  1 2 3 2 1
			1 2 3 4 3 2 1

*/

import java.util.Scanner;
class PalindromicSandglassorHourglass 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		int star = row;
		int space = 0;
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=space;j++)
			{
                 System.out.print(" " + " ");
			}
			int num = 1;
			for (int k = 1;k<=star;k++)
			{
			   if (k<=star/2)
			   {
				   System.out.print(num++  + " ");
			   }
			   else
				{
				   System.out.print( num-- + " ");
			   }
			}
			if (i<=row/2)
			{
				star = star - 2;
			     space++;
			}
			else
			{
				star = star + 2;
			     space--;
			}
			System.out.println();
		}
	}
}

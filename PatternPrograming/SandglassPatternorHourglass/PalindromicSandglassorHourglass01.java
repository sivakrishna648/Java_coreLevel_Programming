/*
			3 2 1 2 3
			  2 1 2
				1
			  2 1 2
			3 2 1 2 3
*/

import java.util.Scanner;
class PalindromicSandglassorHourglass01 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		int star = row;
		int space = 0;
		int num = row/2+1;
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=space;j++)
			{
                 System.out.print(" " + " ");
			}
			int n = num;
			for (int k = 1;k<=star;k++)
			{
			   if (k<=star/2)
			   {
				   System.out.print(n--  + " ");
			   }
			   else
				{
				   System.out.print( n++ + " ");
			   }
			}
			if (i<=row/2)
			{
				star = star - 2;
			     space++;
				 num--;
			}
			else
			{
				star = star + 2;
			     space--;
				 num++;
			}
			System.out.println();
		}
	}
}

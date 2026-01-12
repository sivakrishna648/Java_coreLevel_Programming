/*
			1 2 3 4 5
			  1 2 3
				1
			  1 2 3
			1 2 3 4 5
*/

import java.util.Scanner;
class SandglassorHourglass01 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		int star = row;
		int space = 0;
		int num = 1;
		for (int i = 1;i<=row;i++)
		{
			int n = num;
			for (int j = 1;j<=space;j++)
			{
                 System.out.print(" " + " ");
			}
			for (int k = 1;k<=star;k++)
			{
				System.out.print(k + " ");
			}
			if (i<=row/2)
			{
				star = star - 2;
			     space++;
				 num++;
			}
			else
			{
				star = star + 2;
			     space--;
				 num--;
			}
			System.out.println();
		}
	}
}

/*
			a a a a a a a
			  b b b b b
				c c c
				  d
				c c c
			  b b b b b
			a a a a a a a
*/


import java.util.Scanner;
class SandglassorHourglass03 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		int star = row;
		int space = 0;
		char ch = 'a';
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=space;j++)
			{
                 System.out.print(" " + " ");
			}
			for (int k = 1;k<=star;k++)
			{
				System.out.print(ch + " ");
			}
			if (i<=row/2)
			{
				star = star - 2;
			     space++;
				 ch++;
			}
			else
			{
				star = star + 2;
			     space--;
				 ch--;
			}
			System.out.println();
		}
	}
}

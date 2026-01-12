/*
			A B C D C B A
			  A B C B A
				A B A
				  A
				A B A
			  A B C B A
			A B C D C B A

*/


import java.util.Scanner;
class PalindromicSandglassorHourglass02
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
			char ch = 'A';
			for (int k = 1;k<=star;k++)
			{
			   if (k<=star/2)
			   {
				   System.out.print(ch  + " ");
				   ch++;
			   }
			   else
				{
				   System.out.print(ch + " ");
				   ch--;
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

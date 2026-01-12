/*
				D C B A B C D
				  C B A B C
					B A B
					  A
					B A B
				  C B A B C
				D C B A B C D
*/

import java.util.Scanner;
class PalindromicSandglassorHourglass03
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		int star = row;
		int space = 0;
		char ch = (char)(65+(row/2));
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=space;j++)
			{
                 System.out.print(" " + " ");
			}
			char ch1 = ch;
			for (int k = 1;k<=star;k++)
			{
			   if (k<=star/2)
			   {
				   System.out.print(ch1  + " ");
				   ch1--;
			   }
			   else
				{
				   System.out.print(ch1 + " ");
				   ch1++;
			   }
			}
			if (i<=row/2)
			{
				star = star - 2;
			     space++;
				 ch--;
			}
			else
			{
				star = star + 2;
			     space--;
				 ch++;
			}
			System.out.println();
		}
	}
}

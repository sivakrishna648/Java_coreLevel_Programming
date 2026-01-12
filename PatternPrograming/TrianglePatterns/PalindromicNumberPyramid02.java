/*
					a
				  a b a
				a b c b a
			  a b c d c b a
			a b c d e d c b a
*/

import java.util.Scanner;
class PalindromicNumberPyramid02 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		int star = 1;
		int space = row-1;

		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=space;j++)
			{
                 System.out.print(" " + " ");
			}
			//char ch = 'a';
			char ch = (char)(96+1);
			for (int k = 1;k<=star;k++)
			{
			   if (k<i)//(k<=star/2)
			   {
				   System.out.print(ch + " ");
				   ch++;
			   }
			   else
				{
				   System.out.print(ch + " ");
				   ch--;
			    }
			}
			star = star + 2;
			space--;
			System.out.println();
		}
	}
	
}

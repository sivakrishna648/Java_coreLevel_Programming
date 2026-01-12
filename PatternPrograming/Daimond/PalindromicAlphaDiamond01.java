/*
			  a
			b a b
		  c b a b c
		d c b a b c d
		  c b a b c
			b a b
			  a
*/

import java.util.Scanner;
class  PalindromicAlphaDiamond01
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		int star = 1;
		int space = row/2;
		char ch = 'a';
		for (int i = 1;i<=row;i++)
		{
			char ch1 = ch;
			for (int j = 1;j<=space;j++)
			{
                  System.out.print(" " + " ");
			}
			for (int k = 1;k<=star;k++)
			{
				if (k<=star/2)
				{
					System.out.print(ch1 + " ");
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
					star = star + 2;
					space--;
					ch++;
				}
				else
				{
					star = star - 2;
					space++;
					ch--;
				}
				System.out.println();
		}
	}
}

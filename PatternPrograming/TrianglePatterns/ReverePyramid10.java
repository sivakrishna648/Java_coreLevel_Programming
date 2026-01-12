/*
			e d c b a b c d e
			  d c b a b c d
				c b a b c
				  b a b
					a

*/


import java.util.Scanner;
class ReverePyramid10

{ 
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's.. ");
		int row = sc.nextInt();
		int star = row * 2-1;
		int space = 0;
		for (int i = 1;i<=row;i++)
		{
			char ch = (char)( 'a' + star/2);
			for (int j = 1;j<=space;j++)
			{
				System.out.print(" " + " ");
			}
			for (int k = 1;k<=star;k++)
			{
				if (k<=star/2)
				{
					System.out.print( ch-- + " ");
				}
				else
				{
					System.out.print( ch++ + " ");
				}
			}
		star = star-2;
		space++;
		System.out.println();
		}
	}
}
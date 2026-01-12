/*
a a a a a a a a a
  b b b b b b b
    c c c c c
      d d d
        e

*/

import java.util.Scanner;
class ReverePyramid04
{ 
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's.. ");
		int row = sc.nextInt();
		int star = row * 2-1;
		int space = 0;
		char ch = (char)(96 + 1);
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=space;j++)
			{
				System.out.print(" " + " ");
			}
			for (int k = 1;k<=star;k++)
			{
                System.out.print( ch + " ");
			}
		star = star-2;
		space++;
		ch++;
		System.out.println();
		}
	}
}
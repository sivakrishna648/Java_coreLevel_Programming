/*

a b c d e
f g h i j
k l m n o
p q r s t
u v w x y

*/

import java.util.Scanner;
class CharPattern 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		System.out.println("Enter the no.of col's ");
		int col = sc.nextInt();
		char ch = 'a';
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=col;j++)
			{
				System.out.print(ch + " ");
				ch++;
			}
			System.out.println();
		}

	}
}

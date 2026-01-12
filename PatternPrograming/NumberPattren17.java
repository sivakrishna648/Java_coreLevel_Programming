/* 
	a 1 b 2
	a 1 b 2
	a 1 b 2
	a 1 b 2
*/

import java.util.Scanner;
class NumberPattren17 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		System.out.println("Enter the no.of col's ");
		int col = sc.nextInt();
		for (int i = 1;i<=row;i++)
		{
			int num = 1;
			char ch = 'a';
			for (int j = 1;j<=col;j++)
			{
				if (j%2==0)
				{
					System.out.print(num + " ");
				}
				else
				{
					System.out.print(ch + " ");
				}
			if (j%2==0)
			{
				num++;
			}
			else
			{
				ch++;
			}
			}
			System.out.println();
		}

	}
}
//row out side the innerloop
//col in side the innerloop

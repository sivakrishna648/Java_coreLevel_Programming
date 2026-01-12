/*
			1
			0 1
			0 1 0
			1 0 1 0
			1 0 1 0 1
*/

import java.util.Scanner;
class TriangleNumberPattern14
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		int step = 0;
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=i;j++)
			{
				step++;
				if (step%2==0)
				{
					System.out.print(0 + " ");
				}
				else 
				{
					System.out.print(1 + " ");
				}
			}
			 
			System.out.println();
		}
	}
}


/*import java.util.Scanner;  // second aproach for this program step = 1 and increment the step after the else block
class TriangleNumberPattern14
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		int step = 1;
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=i;j++)
			{
				if (step%2==0)
				{
					System.out.print(0 + " ");
				}
				else 
				{
					System.out.print(1 + " ");
				}
				  step++;
			}
			 
			System.out.println();
		}
	}
}*/
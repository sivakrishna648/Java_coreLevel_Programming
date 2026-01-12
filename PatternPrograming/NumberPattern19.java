/*
	1 a 2 b
	1 c 2 d
	1 e 2 f
	1 g 2 h
*/
import java.util.Scanner;
class   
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
			int num = 1;
			for (int j = 1;j<=col;j++)
			{
				if (j%2==0)
				{
					System.out.print(ch + " ");
					ch++;
				}
				else
				{
					System.out.print(num + " ");
					num++;
				}
			}
			System.out.println();
		}

	}
}
//row out side the innerloop
//col in side the innerloop
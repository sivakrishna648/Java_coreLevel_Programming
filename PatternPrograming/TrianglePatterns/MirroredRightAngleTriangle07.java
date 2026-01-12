/*
				e
			  d e
			c d e
		  b c d e
		a b c d e

*/

import java.util.Scanner;
class MirroredRightAngleTriangle07
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=row;j++)
			{
                if (i+j>=row+1)
                {
					System.out.print( (char)(96 + j) + " ");
                }
				else
				{
                    System.out.print(" " + " ");
			    }
		}
		System.out.println();
	}
}
}


/*
import java.util.Scanner;
class MirroredRightAngleTriangle7
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		for (int i = 1;i<=row;i++)
		{
			char ch = 'a';                                                     
			for (int j = 1;j<=row;j++)
			{
                if (i+j>=row+1)
    
					System.out.print(ch + " ");
            
				else
                    System.out.print(" " + " ");
				ch++;
		}
		System.out.println();
	}
}
}*/

/*
				e
			  d e
			c d e
		  b c d e
		a b c d e
*/
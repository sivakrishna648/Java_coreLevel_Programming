
import java.util.Scanner;
class NthAutomorphicnumber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n value..");
		int n = sc.nextInt();
		int countautomorphic = 0;
		for (int i = 1; ;i++)
		{
			int num = i;
			int temp = num;
			int count = 0;
			int expo = 1;
			int sqrt = i * i;
			while (num>0)
			{
                expo = expo * 10;
				num = num/10;
			}
			int ld = sqrt%expo;
			if (temp == ld)
			{
                  countautomorphic++;
				  System.out.print(temp+ " ");

			}
		if (countautomorphic == n)
		{
			break;
		}

		}
		System.out.println();
	}
}

import java.util.Scanner;
class evilnumberare 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num value..");
		int n = sc.nextInt();
		for (int i = n+1; ;i++)
		{
           int num = i;
		   int binary = 0;
		int place = 1;
		int count = 0;
		while (num>0)
		{
			int rem = num%2;
			if (rem == 1)
			{
				count++;
			}
			binary = binary + rem * place;
			place = place * 10;
			num = num/2;
		}
		if (count%2==0)
		{
			System.out.print(i+ " ");
			break;
		}
		}
		System.out.println();
	}
}

import java.util.Scanner;
class Nthseriresspynumber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter any number...");
		int n = sc.nextInt();
		int countspy = 0;
		for (int i = 1; ;i++)
		{
			int num = i;
			int temp = num;
		int sum = 0;
		int pord = 1;
		while (num>0)
		{
			int ld = num%10;
			sum = sum + ld;
			pord = pord * ld;
			num = num/10;
		}
		if (sum == pord)
		{
			countspy++;
            System.out.print(temp+ " ");
		}
		if (countspy == n)
		{
			break;
		}
		}
		System.out.println();
	}
}

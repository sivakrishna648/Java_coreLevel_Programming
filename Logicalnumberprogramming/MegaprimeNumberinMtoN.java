import java.util.Scanner;
class MegaprimeNumberinMtoN 
{
	public static boolean checkprime(int num)
	{
		int count = 0;
		for (int i = 1;i<=num;i++)
		{
			if (num%i == 0)
			{
				count++;
			}
		}
		return count == 2;
	}
	public static void lastdigitisprime(int num)
	{
		int temp1 = num;
		while (num>0)
		{
			int ld = num%10;
			if (ld!=2 && ld!=3 && ld!=5 && ld!=7)
			{
				break;
			}
			num = num/10;
		}
		if (num == 0)
		{
			System.out.println(temp1);
		}
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Emter m value");
		int m = sc.nextInt();
		System.out.println("Emter n value");
		int n = sc.nextInt();

		for (int i = m;i<=n;i++)
		{
			int num = i;

		if (checkprime(num))
		{
			lastdigitisprime(num);
		}
        }
    }

}

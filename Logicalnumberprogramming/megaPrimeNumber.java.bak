
import java.util.Scanner;
class megaPrimeNumber 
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
			System.out.println(temp1+" is a mega prime Number");
		}
		else
		{
			System.out.println(temp1+" is not a mega prime Number");
		}
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		int temp = num;
        if (checkprime(num))
        {
			System.out.println(temp+ " is a prime number");
        }
		else
		{
            System.out.println(temp+ " is not a prime number");
		}
		
		lastdigitisprime(num);

	}
}


import java.util.Scanner;
class Usingmethod_reverse_the_number 
{
	public static void reverse(int num) 
	{
		int rev = 0;
		while (num>0)
		{
			int ld = num%10;
			rev = (rev*10) + ld;
			num = num/10;
		}
		System.out.println("reverse number is"+rev);
	}

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		reverse(num);
	}
}

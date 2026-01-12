import java.util.Scanner;
class evenpalindrome 
{
	public static boolean palindrome(int num)
	{
		int rev = 0;
		int original = num;
		while (num>0)
		{
			int ld = num%10;
			rev = rev * 10 + ld;
			num = num/10;
		}
		return original == rev;
	}
	public static boolean iseven(int num)
	{
		return num%2==0;
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter m value");
		int m = sc.nextInt();
		System.out.println("Enter n value");
		int n = sc.nextInt();
			
		for (int i = m;i<=n;i++)
		{
			if (iseven(i) && palindrome(i))
			{
				System.out.print(i + " ");
			}
		}
              System.out.println();
		

	}
}

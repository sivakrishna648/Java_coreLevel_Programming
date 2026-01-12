import java.util.Scanner;
class nextPalindromenumber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter any number..");
		int num = sc.nextInt();

		for (int i = num+1; ;i++)
		{
			int n = i;
			int rev = 0;
			while (n>0)
			{
				int ld = n%10;
				rev = rev * 10 + ld;
				n = n/10;
			}
			if(rev == i)
			{
			      System.out.println(i+ " is the next palindrome"+num);
		           break;
			}
		}
		
	}
}

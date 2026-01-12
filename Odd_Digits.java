 import java.util.Scanner;
class Odd_Digits 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter any number: ");
		int num = sc.nextInt();
        int temp = num;
		int product = 1;

		while(num>0)
		{
			int ld = num%10;
			if (ld%2!=0)
			{
			  product = product*ld;
			}
			num = num/10;
		}
		System.out.println("The Product of given number"+temp+"= "+product);
		
	}
}

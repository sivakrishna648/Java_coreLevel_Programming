import java.util.Scanner;
class evil 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		int binary = 0;
		int count = 0;
		int place = 1;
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
         System.out.println("no of 1's "+count);
         System.out.println("Binary value "+binary);
		if (count%2==0)
		{
			System.out.println(" is evil number");
		}
		else
		{
			System.out.println(" is not a evil number");
		}
	}
}

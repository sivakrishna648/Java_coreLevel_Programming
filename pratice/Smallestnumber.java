import java.util.Scanner;
class Smallestnumber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number..");
		int num = sc.nextInt();
		int small = 9;
		while (num>0)
		{
			int ld = num%10;
			if (ld<small)
			{
				small = ld;
			}
			num = num/10;
		}
		System.out.println(small);
	}
}

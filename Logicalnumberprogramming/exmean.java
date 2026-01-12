import java.util.Scanner;
class exmean 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter any number...");
		int num = sc.nextInt();
		int meansum = 0;
		int exsum = 0;

		int last = num%10;
		num = num/10;

		while (num>9)
		{
			int ld = num%10;
			meansum = meansum + ld;
			num = num/10;
		}
         exsum = last + num;
		System.out.println(meansum);
		System.out.println(exsum);
	}
}

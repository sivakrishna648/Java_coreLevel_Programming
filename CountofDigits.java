
import java.util.Scanner;
class CountofDigits 
{
	public static void main(String[] args) 
	{
		System.out.println("Enter any number....");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		int temp = num;
		int count = 0;

		while (num>0)
		{
			num = num/10;
			count++;
		}
		System.out.println("the number of digits"+temp+"=" +count);
}
}

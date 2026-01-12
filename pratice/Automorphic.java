
import java.util.Scanner;
class Automorphic 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number.");
		int num = sc.nextInt();
		int temp = num;
		int count = 0;
		int expo = 1;
		int sqrt = num * num;
		while (num>0)
		{
			num = num/10;
			count++;
			expo = expo * 10;
		}
		int ld = sqrt%expo;
		if (temp == ld)
		{
			System.out.println(" is a automorphic number");
		}
		else
		{
			System.out.println(" is not a automorphic number");
		}
	}
}

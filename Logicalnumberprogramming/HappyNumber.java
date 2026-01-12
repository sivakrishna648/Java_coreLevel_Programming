
import java.util.Scanner;
class HappyNumber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number..");
		int num = sc.nextInt();
		int temp = num;
		while (true)
		{
			int sum = 0;
			while (num>0)
			{
				int ld = num%10;
				int sqrt = ld * ld;
				sum = sum + sqrt;
				num = num/10;
			}
			num = sum;
			
			if (num == 1)
			{
				System.out.println(" is a happy number ");
				break;
			}
				else if(num == 4)
			{
               System.out.println(" is a sad number ");
			   break;
				}
		}
	}
}

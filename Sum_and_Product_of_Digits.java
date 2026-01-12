import java.util.Scanner;
class Sum_and_Product_of_Digits 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter any number: ");
		int num = sc.nextInt();
        int temp = num;
		int product = 1;
		int sum = 0;

		while(num>0)
		{
			int ld = num%10;
			sum = sum + ld;
			product = product*ld;
			num = num/10;
		}
		System.out.println("The sum of given number"+temp+"= "+sum);
		System.out.println("The Product of given number"+temp+"= "+product);
		
	}
}

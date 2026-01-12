import java.util.Scanner;
class sumof_Last_Digit 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter any number: ");
		int num = sc.nextInt();
		int temp = num;
        int sum = 0;
		while (num>0)
		{
			int ld = num%10;
		    sum = sum + ld;
			num = num/10;
		}
		System.out.println("The Sum of last_Digits of"+temp+"= " +sum);
	}
}

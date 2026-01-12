import java.util.Scanner;
class SmallestNumber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		int temp = num;
		int smallest = 9;
		while (num >0)
		{
			int ld = num%10;
			if (ld<smallest)
			smallest = ld;
			num = num/10;
		}
		System.out.println(smallest+ " is the smallest Digit in " +temp);
	
		}
	}

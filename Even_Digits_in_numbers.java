import java.util.Scanner;
class Even_Digits_in_numbers 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number: ");
		int num = sc.nextInt();
        int temp = num;
		while(num>0)
		{
			int ld = num%10;
			if(ld%2==0)
			{
				System.out.println("The Even_Digits_of_numbers"+temp+"= "+ld);
			}
			num = num/10;
		}
	}
}

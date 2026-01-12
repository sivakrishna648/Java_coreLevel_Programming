
import java.util.Scanner;
class Palidrome 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		int temp = num;
		int n = 0;
		while (num>0)
		{
			int ld = num%10;
			n = (n*10) + ld;
			num = num/10;
			
		}
		System.out.println(n);
		if (temp == n)
		{
           System.out.println("palidrome");
		}
		else
		{
          System.out.println(" not a palidrome");
		}
	}
}

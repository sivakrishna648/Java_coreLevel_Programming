 
import java.util.Scanner;
class NextLucas 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
			int a = 2;
			int b = 1;
			int c = 0;

			while(true)
			{
				if (a>num)
			{
				System.out.println(a+ "is a next lucas number"+num);
				break;
			}
				c = a + b;
				a = b;
				b = c;
			}
			
		}

	}

import java.util.Scanner;
class HappynumbersMtoN 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter m number..");
        int m = sc.nextInt();
		System.out.println("Enter n number..");
        int n = sc.nextInt();
		for (int i = m;i<=n;i++)
		{
			int num = i;
			while (true)
			{
				
				int sum  = 0;
				int temp = num;

				while (temp>0)
				{
					int ld = temp%10;
					int sqrt = ld * ld;
					sum = sum + sqrt;
					 temp = temp/10;
				}
				num = sum;

				if (num == 1)
				{
					System.out.print(i+ " ");
					break;
				}
				if (num == 4) {
                          break;
                      }

			}
		}
		System.out.println();
	}
}

import java.util.Scanner;
class BinarytoDecimal
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any Binary Value..");
		int Binary = sc.nextInt();
		int temp = Binary;
		int decimal = 0;
		int power = 0;
		while (Binary>0)
		{
			int ld = Binary%10;
			if (ld == 1)
			{
				int expo = 1;
				for (int i = 1;i<=power;i++)
				{
					expo = expo * 2;
				}
				decimal = decimal + expo;
			}
			power++;
			Binary = Binary/10;
		}
		System.out.println(decimal);
	}
}

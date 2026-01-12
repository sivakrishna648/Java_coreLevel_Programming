
import java.util.Scanner;
class Euclidionalgorithmforhcf 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num1...");
		int num1 = sc.nextInt();
		System.out.println("Enter num2...");
		int num2 = sc.nextInt();
		int temp = num2;
		while (num2!=0)
		{
			int rem = num1%num2;
			num1 = num2;
			num2 = rem;
		}
		System.out.println("the highest common factors of "+num1+" and "+temp+" = "+num1);
	}
}

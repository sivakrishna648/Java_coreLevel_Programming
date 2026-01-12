import java.util.Scanner;
class CubeofDigits 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number");
		int num = sc.nextInt();

		while (num>0)
		{  
			int ld = num%10;
			int res = ld*ld*ld;
            System.out.println("cube of "+ld+"=" +res);
			num = num/10;
			
		}
	}
}

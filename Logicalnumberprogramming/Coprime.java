import java.util.Scanner;
class Coprime 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter m value.");
		int m = sc.nextInt();
		System.out.println("Enter n value.");
		int n = sc.nextInt();
		int sm = 0;
		if (m<=n)
		{
			sm = m;
		}
		else
		{
			sm = n;
		}
		int hcf = 0;
		for (int i = 1;i<=sm;i++)
		{
			if (m%i==0 && n%i==0)
			{
				hcf = i;
			}
		}
		if(hcf == 1)
		System.out.println(m+" and "+n+" is a co-prime number");
		else
		{
			System.out.println(m+" and "+n+" is not  a co-prime number");
		}
		
	}
}

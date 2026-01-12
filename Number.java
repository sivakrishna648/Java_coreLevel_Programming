import java.util.*;
class Number 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("ENTER THE M VALUE");
		int m = sc.nextInt();
		System.out.print("ENTER THE N VALUE");
        int n = sc.nextInt();
        System.out.println("The Number in the range of "+ m +"to "+n+ "=");
		for (int i=m;i<=n ;i++)
		{
			System.out.println(i);
		}
	}
}

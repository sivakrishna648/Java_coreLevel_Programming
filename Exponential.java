import java.util.*;
class Exponential 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("ENTER THE X VALUE: ");
		int x = sc.nextInt();
		System.out.print("ENTER THE N VALUE: ");
        int n = sc.nextInt();
      
	    int expo = 1;

		for (int i=1;i<=n ;i++)
		{
		  expo = expo * x; 
		}
		System.out.println("The Exponential value of" +x+"to the power of"+n+"= " +expo);
	}
}
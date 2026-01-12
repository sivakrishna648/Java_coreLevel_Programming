// write a java programming to find the saddle point [least element] of 2D MATRIX 

import java.util.Arrays;
class SaddlePoint 
{
	public static void main(String[] args) 
	{
		int[][] arr = {{1,2,3,4},{4},{7,8,9}};
		int min = Integer.MAX_VALUE;
		int Indexi = 0;
		int Indexj= 0;
		for (int i = 0;i<arr.length;i++)
		{
			for (int j = 0;j<arr[i].length;j++)
			{
				if (arr[i][j] < min)
				{
					Indexi = i;
					Indexj = j;
					min = arr[i][j];
					
				}
			}
		}
		System.out.println("["Indexi" + "Indexj"]");
		System.out.println("min value" + min);
	}
}

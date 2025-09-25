package basicprograms;
import java.util.*;
public class matrix_90_degree_rotation 
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size : ");
		int n = sc.nextInt();
		int mat[][] = new int[n][n];
		System.out.print("Enter elements: ");
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<n;j++)
			{
				mat[i][j] = sc.nextInt();
			}
		}
		for(int j=0;j<n;j++)
		{
			for(int i=n-1;i>=0;i--)
			{
				System.out.print(mat[i][j]+" ");
			}
			System.out.println();
		}
	}
}

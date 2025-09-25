package basicprograms;
import java.util.*;
public class matrix_270_degree_rotation 
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter row: ");
		int r = sc.nextInt();
		System.out.println("Enter colums: ");
		int c = sc.nextInt();
		int mat[][] = new int[r][c];
		int ans[][]=new int[c][r];
		System.out.print("Enter elements: ");
		for(int i=0;i<r;i++)
		{
			for(int j=0;j<c;j++)
			{
				mat[i][j] = sc.nextInt();
			}
		}
		// transpose...
		for(int i=0;i<r;i++)
		{
			for(int j=0;j<c;j++)
			{
				ans[j][i]=mat[i][j];
			}
		}
		// print..
		for(int i=c-1;i>=0;i--)
		{
			for(int j=0;j<r;j++)
			{
				System.out.print(ans[i][j]+" ");
			}
			System.out.println();
		}
		
	}
}

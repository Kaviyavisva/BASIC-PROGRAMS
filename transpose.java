package basicprograms;
import java.util.*;
public class transpose 
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner (System.in);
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
		for(int i=0;i<n;i++)
		{
			for(int j=i+1;j<n;j++)
			{
				int temp=mat[i][j];
				mat[i][j]=mat[j][i];
				mat[j][i] = temp;
			}
		}
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<n;j++)
			{
				System.out.print(mat[i][j]+" ");
			}
			System.out.println();
		}
		
		
	}
}

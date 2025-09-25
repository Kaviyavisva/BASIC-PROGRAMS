package basicprograms;
import java.util.*;
public class merge 
{
	/*public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr1=new int[n];
		for(int i=0;i<n;i++) {
			arr1[i]=sc.nextInt();
		}
		
		int m=sc.nextInt();
		int[] arr2=new int[m];
		for(int i=0;i<m;i++) {
			arr2[i]=sc.nextInt();
			
		}
		int[] arr3=new int[n+m];
		for(int i=0;i<n;i++) {
			arr3[i]=arr1[i];
		}
		for(int i=0,j=n;i<m && j<n+m;i++,j++) {
			arr3[j]=arr2[i];
		}
		
		Arrays.sort(arr3);
		for(int i=0;i<n+m;i++) {
			System.out.print(arr3[i]+" ");
		}
}*/
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str=sc.next();
		int n=sc.nextInt();
		int len=str.length();
		String rotated = str.substring(len-n)+str.substring(0, len-n);
		System.out.print(rotated);
		
	}
}

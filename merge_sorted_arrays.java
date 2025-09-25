package basicprograms;
import java.util.*;
public class merge_sorted_arrays 
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner (System.in);
		System.out.print("Enter array size1: ");
		int n = sc.nextInt();
		int arr1[]=new int [n];
		System.out.print("Enter array size2: ");
		int m = sc.nextInt();
		int arr2[] = new int[m];
		System.out.print("Enter no. of elements to be chosen from array 1: ");
		int a = sc.nextInt();
		System.out.print("Enter no. of elements to be chosen from array 2: ");
		int b = sc.nextInt();
		System.out.print("Enter array 1 elements: ");
		for(int i=0;i<n;i++)
			arr1[i]=sc.nextInt();
		System.out.print("Enter array 2 elements: ");
		for(int i=0;i<m;i++)
			arr2[i]=sc.nextInt();
		ArrayList <Integer> list = new ArrayList<>();
		for(int i=0;i<a;i++)
			list.add(arr1[i]);
		for(int i=0;i<b;i++)
			list.add(arr2[i]);
		Collections.sort(list);
		System.out.print(list);
	}
}

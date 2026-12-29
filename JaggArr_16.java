//(16) Write a program to calculate the sum of all elements in a //jagged array of integers.


import java.util.*;
class JaggArr_16{
	public static void main(String args []){
		Scanner sc=new Scanner(System.in);
		System.out.println("enter total row:");
		
		int n=sc.nextInt();
		int sum=0;
			
		int[][] arr=new int[n][];
		
		for(int i=0;i<n;i++){
			System.out.print("enter size of "+i+"row:");
			int m=sc.nextInt();
			arr[i]=new int[m];
			for(int j=0;j<m;j++){
			System.out.print("enter arr["+i+"]["+j+"]:");
			arr[i][j]=sc.nextInt();
			sum=sum+arr[i][j];
			}
		}
		
		System.out.println("sum of all jagged arr element is:"+sum);
		
		
	}
}





 

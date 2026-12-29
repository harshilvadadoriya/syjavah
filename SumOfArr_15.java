//(15) Write a program to find the sum of an array using recursion. 

import java.util.Scanner;
class SumOfArr_15{
	
	
	static int sumArr(int[] arr,int l,int sum){
		
	
		if(l==(arr.length)){
			return sum;
		}else{
			sum+=arr[l];
			return sumArr(arr,l+1,sum);
		}
		
		
		
	}
	
	public static void main(String args []){
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("enter size of arr:");
		int n=sc.nextInt();
		
		int a[]=new int[n];
		for(int i=0;i<a.length;i++){
			a[i]=sc.nextInt();
		}
		
		System.out.println("sum of array element ="+sumArr(a,0,0));
		
		
	}
}








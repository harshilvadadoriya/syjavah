import java.util.Scanner;

class UserInput{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter Name:");
		String name=sc.nextLine();
		
		System.out.print("Enter Age:");
		int age=sc.nextInt();
		
		System.out.print("Enter Height:");
		float h=sc.nextFloat();
		
		System.out.print("Enter Gender(true for male & false for woman):");
		boolean g=sc.nextBoolean();
		
		System.out.print("Enter Grade:");
		char c=sc.next().charAt(0);
		
		
		System.out.println("name="+name);
	    System.out.println("age="+age);
		System.out.println("height="+h);
		System.out.println("gender="+g);
		System.out.println("grade="+c);

		
	}
}






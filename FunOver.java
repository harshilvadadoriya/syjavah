
class FunOver{
	
	static int sumV(int a,int b){
		return (a+b);
	}
	static int sumV(int a,int b,int c){
		return (a+b+c);
	}
	static double sumV(double a,float b){
		return (a+b);
	}
	
	public static void main(String args[]){
		System.out.println("sum="+sumV(10,20));
		System.out.println("sum="+sumV(10,20,30));
		System.out.println("sum="+sumV(10.20f,30.22f));
	}
}


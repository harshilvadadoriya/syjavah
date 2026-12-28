
class RangeLoop{
	public static void main(String [] args){
		info(10,20.33,99.99,22.1,45);
	}
	
	static void info(double...d){
		double total=0;
		int count=0;
		for(double a:d){
			total=total+a;
			count++;
			System.out.println("value "+count+"="+a);
		}
		System.out.println("total="+total);
		System.out.println("count="+count);
	}
	
}




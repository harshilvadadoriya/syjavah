
class Fun{
	public static void main(String args[]){
		
		Fun ob=new Fun();
		
		double area=ob.area(2.2f);
		System.out.println("area="+ area);
	}
	
	 double area(float r){
		return (3.14*r*r);
	}
}




//abstraction:-use data without knowing it's backgrowund details. and it is consept of oop.
//abstract class & abstract method is java language feature.
//abstract class is collection of abstact & normal method & it's object not possiable.
//abstaction and abstact keyword is diffirent meaning.
//in real programming abstact class & method use for implement idia in future....
abstract class MyFuturePlan{
	abstract void plan1();
}

class Emplement extends MyFuturePlan{
void plan1(){
			System.out.println("plan 1 extends");
		}	
}

class AbtractMethod{
	public static void main(String args[]){
		Emplement ob=new Emplement();
		ob.plan1();
	}
}



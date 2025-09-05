package session19;


class Animal
{
	String color = "white";
	
	void eat(){
		
		System.out.println("Eating...");
		
	}
	
	
}

class Dog extends Animal
{
	String color= "Brown";
	
	void display(){
		System.out.println(super.color);
	}
	
void eat(){
		
		//System.out.println("Eating Bread");
		super.eat();
	}
}

public class SuperKeywordDemo {
	
	public static void main(String[] args) {
		Dog d = new Dog();
		d.display();
		d.eat();
	
		
	}
	
	
	

	
	

}

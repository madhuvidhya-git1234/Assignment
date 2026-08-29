package lastsundayassignment;

public class AnimalSound {
	public void sound(){
	     System.out.println( " Animal sound");
	}
	}
	class Dog  extends AnimalSound  {
		public void sound() {
			System.out.println( "dog barks");
		}
	}
	class Cat extends AnimalSound  {
		public void sound() {
			System.out.println( " cat meows");
		}
	}
	// driver class
	class DriverAnimalSoundDogCat{
		public static void main (String []args) {
			AnimalSound f=new Dog();
			AnimalSound   f1=new Cat();
			f.sound();
			f1.sound();
			
		}
	}



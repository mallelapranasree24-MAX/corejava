package svpp;


	

	interface Animal {
	    void sound();
	    void eat();
	}

	class Dog implements Animal {
	    public void sound() {
	        System.out.println("Dog barks");
	    }

	    public void eat() {
	        System.out.println("Dog eats biryani");
	    }
	}

	public class Animal3{
	    public static void main(String[] args) {
	        Dog d = new Dog();
	        d.sound();
	        d.eat();
	    }
	}



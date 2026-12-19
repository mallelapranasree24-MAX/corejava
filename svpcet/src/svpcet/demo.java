	package svpcet;

public class Empolyee {
	String name;
	Employee (String name) {
		this.name=name;
	}
	void display() {
		
		System.out.println(name);
	}
	public static void main(String[] args) {
		Employee e=new Employee("sweety");
	e.display();
	Employee e1=new Employee("prana");
	e1.display();
	
	
	}
}
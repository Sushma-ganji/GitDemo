package test;

public class PS2 extends PS3 {

	int a;

	// default Constructor

	public PS2(int i) {
		super(i); // parent class constructor is invoked -> immediate parent class instance/Object (super)
		this.a = i; // this keyword

	}

	public int increment() {
		a += 1;
		return a;
	}

	public int decrement() {
		a -= 1;
		return a;
	}

}

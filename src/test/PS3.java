package test;

public class PS3 {

	int a;

	public PS3(int a) {
		this.a = a; // current variable = instance variable  --> refers to current class instance/Object (this)
	}

	public int multiplyTwo() {
		a *= 2;
		return a;
	}

	public int multiplyFour() {
		a *= 4;
		return a;
	}
}

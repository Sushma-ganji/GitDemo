package test;

import org.testng.annotations.Test;

public class PS1 extends PS {

	@Test
	public void testRun() {
		int a = 9;
		PS2 p = new PS2(a); // Parameterized constructor
		testMethod2(); // parent class
		System.out.println(p.increment() + " " + p.decrement());

		// PS3 p3 = new PS3(a);
		System.out.println(p.multiplyTwo() + " " + p.multiplyFour());
	}

}

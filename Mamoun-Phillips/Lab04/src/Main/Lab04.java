package Main;

import add.Add;
import divide.Divide;
import modulo.Modulo;
import multiply.Multiply;
import subtract.Subtract;

public class Lab04 {
	public static void main(String[] args) {
		
		Add a = new Add(2, 10);
		System.out.println(a.toString());
		a.changeVals(3, 3);
		System.out.println("Changed Values: " + a.toString());
		
		Divide b = new Divide(3, 5);
		System.out.println(b.toString());
		b.changeVals(4, 4);
		System.out.println("Changed Values: " + b.toString());
		
		Modulo c = new Modulo(3, 5);
		System.out.println(c.toString());
		c.changeVals(4, 4);
		System.out.println("Changed Values: " + c.toString());
		
		Multiply d = new Multiply(3, 5);
		System.out.println(d.toString());
		d.changeVals(4, 4);
		System.out.println("Changed Values: " + d.toString());

		Subtract f = new Subtract(3, 5);
		System.out.println(f.toString());
		f.changeVals(4, 4);
		System.out.println("Changed Values: " + f.toString());
		
	}
}

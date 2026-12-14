package multiply;

public class Multiply {
	private int n1;
	private int n2;
	
	public Multiply(int n1, int n2) {
		this.n1 = n1;
		this.n2 = n2;
	}
	
	public int getResult() {
		return n1 * n2;
	}
	
	public void changeVals(int n1, int n2) {
		this.n1 = n1;
		this.n2 = n2;
	}
	
	public String toString() {
		return n1 + " * " + n2 + " = " + getResult();
	}
}

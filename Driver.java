public class Driver {
	public static void main(String [] args) {
	Polynomial p = new Polynomial();
	System.out.println(p.evaluate(3));
		double [] c1 = {6, 5};
		int [] e1 = {0, 4};
		Polynomial p1 = new Polynomial(c1, e1);
		double [] c2 = {-2, -9};
		int [] e2 = {1, 4};
		Polynomial p2 = new Polynomial(c2, e2);

		System.out.println("p1 = " + p1.toString());
		System.out.println("p2 = " + p2.toString());
		System.out.println("p1 + p2 = " + p2.add(p1));
	}
}

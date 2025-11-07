package p2;

public class P2_main {
	public static void main(String[] args) {
		int a = 0;
		int b = 2;
		int c = 90;
		int d = 0;

		d = 0;

		if (a == b) {
			d++;
		}
		if (a == b || a == c) {
			d++;
		}
		if (a + b >= c) {
			d++;
		}
		if (a + b + c >= 100) {
			d++;
		}
		System.out.println("Es sind " + d + " Eigenschaften erfüllt");

	}
}

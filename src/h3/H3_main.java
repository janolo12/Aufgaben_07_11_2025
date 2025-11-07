package h3;

public class H3_main {
	public static void main(String[] args) {
		int max = 100;
		int fix = 20;
		int wartend = 5;
		boolean istvoll = true;

		while (fix < max && wartend > 0) {
			fix++;
			wartend--;
		}
		if (fix == max) {
			istvoll = true;
		} else {
			istvoll = false;
		}
		System.out.println("istvoll = "+ istvoll);
	}
}

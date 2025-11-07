package h1;

public class H1_main {
	public static void main(String[] args) {
		double guthaben = -100;
		double monEingang = 200;
		int rating = -2;
		boolean warnhinweis = false;
		boolean negativ = false;

		if (guthaben < 0) {
			negativ = true;
			if (Math.abs(monEingang) >= Math.abs(guthaben)) {
				rating++;

			} else {
				rating--;
			}
		} else {
			negativ = false;
		}

		if (guthaben == 0) {
			rating = rating + 2;
		}
		if (guthaben > 0) {
			rating = rating + 3;
		}
		if (guthaben < 0 && Math.abs(monEingang) < Math.abs(guthaben) && rating < 0) {
			warnhinweis = true;
		} else {
			warnhinweis = false;
		}
		System.out.println("Guthaben = " + guthaben);
		System.out.println("monEingang = " + monEingang);
		System.out.println("Rating = " + rating);
		System.out.println("warnhinweis = " + warnhinweis);
		System.out.println("Negativ = " + negativ);

	}

}

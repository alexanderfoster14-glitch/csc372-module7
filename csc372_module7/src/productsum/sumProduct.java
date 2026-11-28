package productsum;

public class sumProduct {

	public static double sumProduct(double[] numbs, int elementPosition, double sumTotal) {
		
		if (elementPosition > 4) {
			return sumTotal;
		}
		else {
			sumTotal = sumTotal * numbs[elementPosition];
			return sumProduct(numbs, elementPosition + 1, sumTotal);
		}
	}

}

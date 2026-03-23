/*
 * Build a shopping bill calculator with these items (use final for prices): Rice 5kg (Rs.250), Oil 1L (Rs.180), Bread (Rs.45), Milk 2L (Rs.90), Eggs 12pc (Rs.84).
Calculate subtotal using arithmetic operators.
Apply 5% GST if subtotal > Rs.500, else 0% GST. Use the ternary operator for this.
Apply a 10% discount if subtotal > Rs.600 (after GST). Again use ternary.
Use compound assignment operators (+=, -=) to build the final total step by step.

Hint: Build the bill step-by-step: subtotal → add GST → subtract discount → final total.
Expected Output (sample):
Subtotal: Rs. 649.00
GST (5%): Rs. 32.45
Discount: Rs. 0.00
TOTAL: Rs. 681.45
 */

public class BillCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		final double priceOfRice = 250;
		final double priceOfOil = 180;
		final double priceOfBread = 45;
		final double priceOfEggs = 84;
		final double subtotal = priceOfRice + priceOfOil + priceOfBread + priceOfEggs;
		double fivePercentGST = subtotal * 0.05;
		double tenPercentDiscount = subtotal * 0.10;

		System.out.println("Subtotal: Rs. " + subtotal);

		double GST = subtotal > 500 ? fivePercentGST : 0.00;
		System.out.println("GST (5%): Rs. " + fivePercentGST);

		double discount = subtotal > 600 ? tenPercentDiscount : 0.00;
		System.out.println("Discount: Rs. " + discount);

		double total = (subtotal + GST);
		total -= discount;

		System.out.println("TOTAL: Rs. " + total);

	}

}

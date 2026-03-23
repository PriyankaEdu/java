/*
 * Write a program with a String variable: String light = "Red"; (test with Red, Yellow, Green).
Use a switch statement to print the appropriate action for each light colour.
Red → 'STOP — Do not proceed.'
Yellow → 'CAUTION — Prepare to stop.'
Green → 'GO — Proceed safely.'
Default → 'UNKNOWN signal — treat as Red.'
Also use a ternary to print: 'Safe to go: true/false' based on whether the light is Green.
Expected Output (sample):
Light: Red
Action: STOP — Do not proceed.
Safe to go: false
 */
public class TrafficSignal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String light = "Green";

		switch (light) {
		case "Red":
			System.out.println("'STOP - Do not proceed'");
			break;

		case "Yellow":
			System.out.println("'CAUTION — Prepare to stop.'");
			break;

		case "Green":
			System.out.println("'GO — Proceed safely.'");
			break;

		default:
			System.out.println("'UNKNOWN signal — treat as Red.'");
			break;
		}

		String safeToGo = light.equals("Green") ? "true" : "false";
		System.out.println("Safe to go: " + safeToGo);

	}

}

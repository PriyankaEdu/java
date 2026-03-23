/* Write a program that converts Celsius to Fahrenheit AND Kelvin. Formula: F = (C * 9/5) + 32, K = C + 273.15. */

public class TemperatureConverter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		double tempInCelsius = 34;

		double tempInKelvin = tempInCelsius + 273.15;

		double tempInFahrenheit = (tempInCelsius * 9 / 5) + 32;

		System.out.println("Temperature in Fahrenheit: " + tempInFahrenheit);
		System.out.println("Temperature in Kelvin: " + tempInKelvin);

	}

}
import java.util.Scanner;
public class WindChillCalculator {
	public double calculateWindChill(double temperature, double windSpeed){
		return (35.74 + (0.6215 * temperature) + ((0.4275 * temperature) - 35.75) * Math.pow(windSpeed,0.16));
	}
	public static void main (String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.println("Enter Wind Speed(in mph) and Temperature(in Fahrenhiet) : ");
		double windSpeed = input.nextDouble();
		double temperature = input.nextDouble();
		input.close();
		WindChillCalculator wC = new WindChillCalculator();
		double windChill = wC.calculateWindChill(temperature, windSpeed);
		 System.out.println("Wind Chill Temperature: " + windChill + " °F");
	}
}
import java.util.Scanner;
class UnitConvertorThree {
    // Method to convert Fahrenheit to Celsius
    public static double convertFahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }
    // Method to convert Celsius to Fahrenheit
    public static double convertCelsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }
    // Method to convert pounds to kilograms
    public static double convertPoundsToKilograms(double pounds) {
        double pounds2kilograms = 0.453592;
        return pounds * pounds2kilograms;
    }
    // Method to convert kilograms to pounds
    public static double convertKilogramsToPounds(double kilograms) {
        double kilograms2pounds = 2.20462;
        return kilograms * kilograms2pounds;
    }
    // Method to convert gallons to liters
    public static double convertGallonsToLiters(double gallons) {
        double gallons2liters = 3.78541;
        return gallons * gallons2liters;
    }
    // Method to convert liters to gallons
    public static double convertLitersToGallons(double liters) {
        double liters2gallons = 0.264172;
        return liters * liters2gallons;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Get inputs for conversion
        System.out.println("Enter Fahrenheit temperature:");
        double fahrenheit = sc.nextDouble();
        double celsiusFromFahrenheit = convertFahrenheitToCelsius(fahrenheit);
        System.out.println("Enter Celsius temperature:");
        double celsius = sc.nextDouble();
        double fahrenheitFromCelsius = convertCelsiusToFahrenheit(celsius);
        System.out.println("Enter weight in pounds:");
        double pounds = sc.nextDouble();
        double kilogramsFromPounds = convertPoundsToKilograms(pounds);
        System.out.println("Enter weight in kilograms:");
        double kilograms = sc.nextDouble();
        double poundsFromKilograms = convertKilogramsToPounds(kilograms);
        System.out.println("Enter volume in gallons:");
        double gallons = sc.nextDouble();
        double litersFromGallons = convertGallonsToLiters(gallons);
        System.out.println("Enter volume in liters:");
        double liters = sc.nextDouble();
        double gallonsFromLiters = convertLitersToGallons(liters);
        System.out.println("\nResults:");
        System.out.println(fahrenheit + " Fahrenheit is " + celsiusFromFahrenheit + " Celsius.");
        System.out.println(celsius + " Celsius is " + fahrenheitFromCelsius + " Fahrenheit.");
        System.out.println(pounds + " pounds is " + kilogramsFromPounds + " kilograms.");
        System.out.println(kilograms + " kilograms is " + poundsFromKilograms + " pounds.");
        System.out.println(gallons + " gallons is " + litersFromGallons + " liters.");
        System.out.println(liters + " liters is " + gallonsFromLiters + " gallons.");
        sc.close(); // Close scanner to avoid resource leaks
    }
}
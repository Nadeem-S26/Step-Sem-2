import java.util.Scanner;
class UnitConvertorTwo {
    // Conversion methods
    public static double convertYardsToFeet(double yards) {
        double yards2feet = 3;
        return yards * yards2feet;
    }
    public static double convertFeetToYards(double feet) {
        double feet2yards = 0.333333;
        return feet * feet2yards;
    }
    public static double convertMetersToInches(double meters) {
        double meters2inches = 39.3701;
        return meters * meters2inches;
    }
    public static double convertInchesToMeters(double inches) {
        double inches2meters = 0.0254;
        return inches * inches2meters;
    }
    public static double convertInchesToCentimeters(double inches) {
        double inches2cm = 2.54;
        return inches * inches2cm;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value in yards:");
        double yards = sc.nextDouble();
        double feetFromYards = convertYardsToFeet(yards);
        System.out.println("Enter the value in feet:");
        double feet = sc.nextDouble();
        double yardsFromFeet = convertFeetToYards(feet);
        System.out.println("Enter the value in meters:");
        double meters = sc.nextDouble();
        double inchesFromMeters = convertMetersToInches(meters);
        System.out.println("Enter the value in inches (for conversion to meters):");
        double inches = sc.nextDouble();
        double metersFromInches = convertInchesToMeters(inches);
        System.out.println("Enter the value in inches (for conversion to centimeters):");
        double inchesForCm = sc.nextDouble();
        double centimetersFromInches = convertInchesToCentimeters(inchesForCm);
        System.out.println("\nResults:");
        System.out.println(yards + " yards is " + feetFromYards + " feet.");
        System.out.println(feet + " feet is " + yardsFromFeet + " yards.");
        System.out.println(meters + " meters is " + inchesFromMeters + " inches.");
        System.out.println(inches + " inches is " + metersFromInches + " meters.");
        System.out.println(inchesForCm + " inches is " + centimetersFromInches + " centimeters.");
        sc.close(); 
    }
}